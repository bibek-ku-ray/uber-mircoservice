package com.uberms.userservice.service.impl;

import com.uberms.userservice.Mapper.PassengerMapper;
import com.uberms.userservice.dto.PassengerRequest;
import com.uberms.userservice.dto.PassengerResponse;
import com.uberms.userservice.model.Passenger;
import com.uberms.userservice.repository.PassengerRepository;
import com.uberms.userservice.service.PassengerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PassengerServiceImpl implements PassengerService {

    private final PassengerRepository passengerRepository;

    @Override
    public PassengerResponse createPassenger(PassengerRequest request) {
        Passenger passenger = Passenger.builder()
                .email(request.getEmail())
                .name(request.getName())
                .phoneCountryCode(request.getPhoneCountryCode())
                .phoneNumber(request.getPhoneNumber())
                .build();

        Passenger savedPassenger = passengerRepository.save(passenger);

        return PassengerMapper.toDto(savedPassenger);
    }
}
