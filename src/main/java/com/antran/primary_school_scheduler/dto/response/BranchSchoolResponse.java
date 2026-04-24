package com.antran.primary_school_scheduler.dto.response;

import com.antran.primary_school_scheduler.enums.TeacherType;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BranchSchoolResponse {
    String id;
    String name;
}
