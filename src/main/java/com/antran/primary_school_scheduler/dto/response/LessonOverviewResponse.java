package com.antran.primary_school_scheduler.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LessonOverviewResponse {
    String id;
    String classSubjectId;
    String subjectName;
    String schoolClassId;
    String className;
    String teacherId;
    String teacherName;
    int lessonCount;
}
