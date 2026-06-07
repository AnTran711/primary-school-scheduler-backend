package com.antran.primary_school_scheduler.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class PinnedItemRequest {
    String classSubjectId;
    String teacherId;
    TimeslotRequest timeslot;
}
