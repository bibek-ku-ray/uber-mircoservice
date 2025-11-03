package com.uberms.userservice.Mapper;

import com.uberms.userservice.dto.PassengerResponse;
import com.uberms.userservice.model.Passenger;

public class PassengerMapper {
    public static Passenger toEntity(PassengerResponse response){
        return Passenger.builder()
                .email(response.getEmail())
                .name(response.getName())
                .phoneCountryCode(response.getPhoneCountryCode())
                .phoneNumber(response.getPhoneNumber())
                .build();
    }

    public static PassengerResponse toDto(Passenger passenger){
        return PassengerResponse.builder()
                .id(passenger.getId())
                .email(passenger.getEmail())
                .name(passenger.getName())
                .phoneCountryCode(passenger.getPhoneCountryCode())
                .phoneNumber(passenger.getPhoneNumber())
                .build();
    }
}
