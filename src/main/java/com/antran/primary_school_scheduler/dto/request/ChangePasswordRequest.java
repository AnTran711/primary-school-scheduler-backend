package com.antran.primary_school_scheduler.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ChangePasswordRequest {
    @NotBlank(message = "Old password is required")
    @Size(min = 5, message = "Old password must be at least 5 characters")
    String oldPassword;

    @NotBlank(message = "New password is required")
    @Size(min = 5, message = "New password must be at least 5 characters")
    String newPassword;
}
