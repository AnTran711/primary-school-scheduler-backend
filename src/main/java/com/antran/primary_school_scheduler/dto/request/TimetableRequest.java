package com.antran.primary_school_scheduler.dto.request;

import jakarta.validation.Valid;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class TimetableRequest {
    @Valid
    List<TimeslotRequest> timeslots;
    @Valid
    List<PinnedItemRequest> pinnedItems;
}
