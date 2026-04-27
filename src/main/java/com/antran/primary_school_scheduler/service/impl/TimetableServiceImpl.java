package com.antran.primary_school_scheduler.service.impl;

import ai.timefold.solver.core.api.solver.SolverJob;
import ai.timefold.solver.core.api.solver.SolverManager;
import com.antran.primary_school_scheduler.dto.request.TimetableRequest;
import com.antran.primary_school_scheduler.dto.response.TimetableResponse;
import com.antran.primary_school_scheduler.entity.*;
import com.antran.primary_school_scheduler.mapper.TimeslotMapper;
import com.antran.primary_school_scheduler.mapper.TimetableMapper;
import com.antran.primary_school_scheduler.repository.ClassSubjectRepository;
import com.antran.primary_school_scheduler.repository.TeacherRepository;
import com.antran.primary_school_scheduler.service.TimetableService;
import com.antran.primary_school_scheduler.util.SecurityUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.ExecutionException;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class TimetableServiceImpl implements TimetableService {
    TeacherRepository teacherRepository;
    ClassSubjectRepository classSubjectRepository;
    TimeslotMapper timeslotMapper;
    TimetableMapper timetableMapper;
    SolverManager<Timetable, UUID> solverManager;

    @Override
    public TimetableResponse solveTimetable(TimetableRequest request) {
        Timetable problem = generateInitialTimetable(request);

        UUID problemId = UUID.randomUUID();

        SolverJob<Timetable, UUID> solverJob = solverManager.solve(problemId, problem);

        Timetable solution;
        try {
            solution = solverJob.getFinalBestSolution();
        } catch (InterruptedException | ExecutionException e) {
            throw new IllegalStateException("Solving failed.", e);
        }

        return timetableMapper.toTimetableResponse(solution);
    }

    private Timetable generateInitialTimetable(TimetableRequest request) {
        Timetable timetable = new Timetable();

        String tenantId = SecurityUtils.getCurrentUserId();

        // Get timeslots
        List<Timeslot> timeslots = timeslotMapper.toTimeslotList(request.getTimeslots());
        timetable.setTimeslots(timeslots);

        // Fetch teachers for the current tenant
        List<Teacher> teachers = teacherRepository.findAllByTenantId(tenantId);
        timetable.setTeachers(teachers);

        // Fetch class subjects for the current tenant and create lessons
        List<ClassSubject> classSubjects = classSubjectRepository.findAllByTenantId(tenantId);
        List<Lesson> lessons = new ArrayList<>();

        classSubjects.forEach(cs -> {
            for (int i = 0; i < cs.getLessonsPerWeek(); i++) {
                Lesson lesson = new Lesson();
                lesson.setClassSubject(cs);
                lessons.add(lesson);
            }
        });

        timetable.setLessons(lessons);

        return timetable;
    }
}
