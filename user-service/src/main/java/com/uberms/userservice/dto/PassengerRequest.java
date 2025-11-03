package com.uberms.userservice.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PassengerRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email
    String email;

    @NotBlank(message = "Phone country code is required")
    @Size(min = 1, max = 4)
    private String phoneCountryCode;

    @NotBlank(message = "Phone is required")
    @Size(min = 10, max = 10)
    @Pattern(regexp = "\\d{10}", message = "Phone must be exactly 10 digits")
    private String phoneNumber;
}
