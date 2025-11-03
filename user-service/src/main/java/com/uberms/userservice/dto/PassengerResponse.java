package com.uberms.userservice.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PassengerResponse {
    private UUID id;
    private String name;
    private String email;
    private String phoneCountryCode;
    private String phoneNumber;

}
