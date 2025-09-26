package com.infosys.vehicle_service.controller;

import com.infosys.vehicle_service.dto.UserVehicleDTO;
import com.infosys.vehicle_service.service.UserVehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vehicles")
public class UserVehicleController {

    @Autowired
    private UserVehicleService vehicleService;

    @PostMapping
    public ResponseEntity<UserVehicleDTO> createVehicle(@Valid @RequestBody UserVehicleDTO dto) {
        UserVehicleDTO createdVehicle = vehicleService.createVehicle(dto);
        return new ResponseEntity<>(createdVehicle, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<UserVehicleDTO>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @GetMapping("/{vehicleNumber}")
    public ResponseEntity<UserVehicleDTO> getVehicleById(@PathVariable String vehicleNumber) {
        return ResponseEntity.ok(vehicleService.getVehicleById(vehicleNumber));
    }
}

