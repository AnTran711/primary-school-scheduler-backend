package com.antran.primary_school_scheduler.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ClassSubjectUpdateRequest {
    @NotNull(message = "Number of lesson per week is required")
    @Min(value = 1, message = "Number of lesson per week must be at least 1")
    int lessonsPerWeek;
}
