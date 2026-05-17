package com.antran.primary_school_scheduler.dto.response;

import com.antran.primary_school_scheduler.enums.Period;
import com.antran.primary_school_scheduler.enums.Shift;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.DayOfWeek;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TimeslotResponse {
    String id;
    DayOfWeek dayOfWeek;
    Shift shift;
    Period period;
}
