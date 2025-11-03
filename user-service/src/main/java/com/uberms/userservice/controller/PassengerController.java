package com.uberms.userservice.controller;

import com.uberms.userservice.dto.PassengerRequest;
import com.uberms.userservice.dto.PassengerResponse;
import com.uberms.userservice.service.PassengerService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/passengers")
@RequiredArgsConstructor
public class PassengerController {

    private final PassengerService passengerService;

    @PostMapping("/create")
    public ResponseEntity<PassengerResponse> createPassenger(@Valid @RequestBody PassengerRequest request) {
        PassengerResponse response = passengerService.createPassenger(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
