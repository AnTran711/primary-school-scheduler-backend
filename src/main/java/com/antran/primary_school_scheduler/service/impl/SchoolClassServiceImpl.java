package com.antran.primary_school_scheduler.service.impl;

import com.antran.primary_school_scheduler.dto.request.SchoolClassRequest;
import com.antran.primary_school_scheduler.dto.response.SchoolClassResponse;
import com.antran.primary_school_scheduler.entity.BranchSchool;
import com.antran.primary_school_scheduler.entity.Grade;
import com.antran.primary_school_scheduler.entity.SchoolClass;
import com.antran.primary_school_scheduler.entity.Teacher;
import com.antran.primary_school_scheduler.exception.AppException;
import com.antran.primary_school_scheduler.mapper.SchoolClassMapper;
import com.antran.primary_school_scheduler.repository.BranchSchoolRepository;
import com.antran.primary_school_scheduler.repository.GradeRepository;
import com.antran.primary_school_scheduler.repository.SchoolClassRepository;
import com.antran.primary_school_scheduler.repository.TeacherRepository;
import com.antran.primary_school_scheduler.service.SchoolClassService;
import com.antran.primary_school_scheduler.util.SecurityUtils;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class SchoolClassServiceImpl implements SchoolClassService {
    SchoolClassRepository schoolClassRepository;
    TeacherRepository teacherRepository;
    BranchSchoolRepository branchSchoolRepository;
    GradeRepository gradeRepository;
    SchoolClassMapper schoolClassMapper;

    @Override
    @Transactional
    public SchoolClassResponse createSchoolClass(SchoolClassRequest request) {
        SchoolClass schoolClass = schoolClassMapper.toSchoolClass(request);

        Teacher homeroomTeacher = teacherRepository.findById(request.getHomeroomTeacherId())
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Teacher not found"));

        schoolClass.setHomeroomTeacher(homeroomTeacher);

        BranchSchool branchSchool = branchSchoolRepository.findById(request.getBranchSchoolId())
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Branch school not found"));

        schoolClass.setBranchSchool(branchSchool);

        Grade grade = gradeRepository.findById(request.getGradeId())
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Grade not found"));

        schoolClass.setGrade(grade);

        return schoolClassMapper.toSchoolClassResponse(schoolClassRepository.save(schoolClass));
    }

    @Override
    @Transactional(readOnly = true)
    public SchoolClassResponse getSchoolClass(String id) {
        var schoolClass = schoolClassRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "School class not found"));

        return schoolClassMapper.toSchoolClassResponse(schoolClass);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SchoolClassResponse> getSchoolClasses() {
        String tenantId = SecurityUtils.getCurrentUserId();
        return schoolClassMapper.toSchoolClassResponseList(schoolClassRepository.findAllByTenantId(tenantId));
    }

    @Override
    @Transactional
    public SchoolClassResponse updateSchoolClass(String id, SchoolClassRequest request) {
        SchoolClass schoolClass = schoolClassRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "School class not found"));

        schoolClassMapper.updateSchoolClass(schoolClass, request);

        if (!schoolClass.getHomeroomTeacher().getId().equals(request.getHomeroomTeacherId())) {
            Teacher newTeacher = teacherRepository.findById(request.getHomeroomTeacherId())
                    .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Teacher not found"));

            schoolClass.setHomeroomTeacher(newTeacher);
        }

        if (!schoolClass.getBranchSchool().getId().equals(request.getBranchSchoolId())) {
            BranchSchool newBranchSchool = branchSchoolRepository.findById(request.getBranchSchoolId())
                    .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Branch school not found"));

            schoolClass.setBranchSchool(newBranchSchool);
        }

        if (!schoolClass.getGrade().getId().equals(request.getGradeId())) {
            Grade newGrade = gradeRepository.findById(request.getGradeId())
                    .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "Grade not found"));

            schoolClass.setGrade(newGrade);
        }

        return schoolClassMapper.toSchoolClassResponse(schoolClassRepository.save(schoolClass));
    }

    @Override
    @Transactional
    public void deleteSchoolClass(String id) {
        SchoolClass schoolClass = schoolClassRepository.findById(id)
                .orElseThrow(() -> new AppException(HttpStatus.NOT_FOUND, "School class not found"));

        // Vì Grade và BranchSchool có List<SchoolClass>, nên remove nó khỏi List đó
        if (schoolClass.getGrade() != null) {
            schoolClass.getGrade().getSchoolClasses().remove(schoolClass);
        }
        if (schoolClass.getBranchSchool() != null) {
            schoolClass.getBranchSchool().getSchoolClasses().remove(schoolClass);
        }

        //  Xóa Teacher reference (vì là OneToOne)
        if (schoolClass.getHomeroomTeacher() != null) {
            schoolClass.getHomeroomTeacher().setSchoolClass(null);
        }

        schoolClassRepository.delete(schoolClass);
    }
}
