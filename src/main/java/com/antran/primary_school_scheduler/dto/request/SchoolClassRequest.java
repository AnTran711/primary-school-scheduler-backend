package com.antran.primary_school_scheduler.dto.request;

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
public class SchoolClassRequest {
    @NotBlank(message = "Name is required")
    @Size(min = 1, max = 50, message = "Name must be between 1 and 50 characters")
    String name;

    @NotNull(message = "Homeroom teacher ID is required")
    String homeroomTeacherId;

    @NotNull(message = "Branch school ID is required")
    String branchSchoolId;

    @NotNull(message = "Grade ID is required")
    String gradeId;
}
