package com.antran.primary_school_scheduler.dto.request;

import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class LessonAssignmentRequest {
    @NotNull
    String classSubjectId;

    List<TeacherAssignmentRequest> assignments;
}
