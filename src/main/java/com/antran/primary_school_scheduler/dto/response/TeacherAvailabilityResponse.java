package com.antran.primary_school_scheduler.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TeacherAvailabilityResponse {
    String teacherId;
    String teacherName;
    int numberOfLessonsPerWeek;
    Long assignedLessons;
}
