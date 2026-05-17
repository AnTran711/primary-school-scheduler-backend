package com.antran.primary_school_scheduler.dto.request;

import com.antran.primary_school_scheduler.enums.Period;
import com.antran.primary_school_scheduler.enums.Shift;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.DayOfWeek;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TimeslotRequest {

    @NotNull(message = "Day of week is required")
    DayOfWeek dayOfWeek;

    @NotNull(message = "Shift is required")
    Shift shift;

    @NotNull(message = "Period is required")
    Period period;
}
