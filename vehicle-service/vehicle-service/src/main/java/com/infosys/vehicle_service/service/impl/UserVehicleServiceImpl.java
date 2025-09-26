package com.infosys.vehicle_service.service.impl;

import com.infosys.vehicle_service.dto.UserVehicleDTO;
import com.infosys.vehicle_service.model.UserVehicle;
import com.infosys.vehicle_service.repository.UserVehicleRepository;
import com.infosys.vehicle_service.service.UserVehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserVehicleServiceImpl implements UserVehicleService {

    @Autowired
    private UserVehicleRepository vehicleRepository;

    @Override
    public UserVehicleDTO createVehicle(UserVehicleDTO dto) {
        if (vehicleRepository.existsById(dto.getVehicleNumber())) {
            throw new IllegalArgumentException("Vehicle with this number already exists.");
        }

        UserVehicle vehicle = new UserVehicle();
        BeanUtils.copyProperties(dto, vehicle);
        vehicleRepository.save(vehicle);
        return toDTO(vehicle);
    }

    @Override
    public List<UserVehicleDTO> getAllVehicles() {
        return vehicleRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public UserVehicleDTO getVehicleById(String vehicleNumber) {
        UserVehicle vehicle = vehicleRepository.findById(vehicleNumber)
                .orElseThrow(() -> new IllegalArgumentException("Vehicle not found"));
        return toDTO(vehicle);
    }

    private UserVehicleDTO toDTO(UserVehicle vehicle) {
        UserVehicleDTO dto = new UserVehicleDTO();
        BeanUtils.copyProperties(vehicle, dto);
        return dto;
    }
}

