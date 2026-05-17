package com.antran.primary_school_scheduler.entity;

import com.antran.primary_school_scheduler.enums.Period;
import com.antran.primary_school_scheduler.enums.Shift;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.DayOfWeek;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
@Table(name = "timeslots")
public class Timeslot extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "id", updatable = false, nullable = false)
    String id;

    DayOfWeek dayOfWeek;
    Shift shift;
    Period period;
}
