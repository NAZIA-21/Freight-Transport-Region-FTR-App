package com.infosys.vehicle_service.service;

import com.infosys.vehicle_service.dto.UserVehicleDTO;

import java.util.List;

public interface UserVehicleService {
    UserVehicleDTO createVehicle(UserVehicleDTO dto);
    List<UserVehicleDTO> getAllVehicles();
    UserVehicleDTO getVehicleById(String vehicleNumber);
}

