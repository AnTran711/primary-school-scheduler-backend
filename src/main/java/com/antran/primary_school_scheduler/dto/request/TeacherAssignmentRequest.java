package com.antran.primary_school_scheduler.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TeacherAssignmentRequest {
    @NotNull
    @NotBlank
    String teacherId;

    @NotNull(message = "Lesson count is required")
    @Min(value = 1, message = "Lesson count must be at least 1")
    int lessonCount;
}
