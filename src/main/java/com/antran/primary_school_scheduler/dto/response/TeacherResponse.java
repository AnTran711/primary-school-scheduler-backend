package com.antran.primary_school_scheduler.dto.response;

import com.antran.primary_school_scheduler.enums.TeacherType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TeacherResponse {
    String id;
    String name;
    int numberOfLessonsPerWeek;
    TeacherType teacherType;
}
