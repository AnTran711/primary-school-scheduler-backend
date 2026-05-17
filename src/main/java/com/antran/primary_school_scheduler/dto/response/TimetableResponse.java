package com.antran.primary_school_scheduler.dto.response;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
import com.antran.primary_school_scheduler.entity.Lesson;
import com.antran.primary_school_scheduler.entity.Timetable;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TimetableResponse {
    List<Lesson> lessons;
    HardSoftScore score;
}
