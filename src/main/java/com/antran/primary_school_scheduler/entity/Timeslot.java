package com.antran.primary_school_scheduler.entity;

import com.antran.primary_school_scheduler.enums.Period;
import com.antran.primary_school_scheduler.enums.Shift;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.DayOfWeek;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class Timeslot {

    DayOfWeek dayOfWeek;
    Shift shift;
    Period period;
}
