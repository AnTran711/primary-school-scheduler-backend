package com.antran.primary_school_scheduler.dto.response;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class SchoolClassResponse {
    String id;
    String name;
    String branchSchoolId;
    String branchSchoolName;
    String homeroomTeacherId;
    String homeroomTeacherName;
}
