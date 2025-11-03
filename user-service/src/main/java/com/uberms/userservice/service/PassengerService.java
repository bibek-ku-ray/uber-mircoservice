package com.uberms.userservice.service;

import com.uberms.userservice.dto.PassengerRequest;
import com.uberms.userservice.dto.PassengerResponse;

public interface PassengerService {
    PassengerResponse createPassenger(PassengerRequest request);
}
