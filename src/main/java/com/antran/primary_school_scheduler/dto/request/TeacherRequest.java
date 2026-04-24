package com.antran.primary_school_scheduler.dto.request;

import com.antran.primary_school_scheduler.enums.TeacherType;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TeacherRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 1, max = 50, message = "Name must be between 1 and 50 characters")
    String name;

    @NotNull(message = "Number of lesson per week is required")
    @Min(value = 1, message = "Number of lesson per week must be at least 1")
    int numberOfLessonsPerWeek;

    @NotNull(message = "Teacher type is required")
    TeacherType teacherType;
}
