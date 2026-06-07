package com.antran.primary_school_scheduler.entity;

import com.antran.primary_school_scheduler.dto.response.TimetableResponse;
import com.antran.primary_school_scheduler.enums.SolveStatus;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TimetableJob {
    String jobId;
    SolveStatus status;
    TimetableResponse result;
    String errorMessage;
}
