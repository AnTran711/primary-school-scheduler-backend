package com.antran.primary_school_scheduler.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SchoolClassResponse {
    String id;
    String name;
    String homeroomTeacherId;
    String homeroomTeacherName;
    String branchSchoolId;
    String branchSchoolName;
    String gradeId;
    String gradeName;
}
