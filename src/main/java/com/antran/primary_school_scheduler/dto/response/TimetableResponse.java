package com.antran.primary_school_scheduler.dto.response;

import ai.timefold.solver.core.api.score.buildin.hardsoft.HardSoftScore;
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
    List<LessonTimetableResponse> lessons;
    HardSoftScore score;
}
