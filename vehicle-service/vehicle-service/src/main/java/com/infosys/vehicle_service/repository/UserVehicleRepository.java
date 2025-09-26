package com.infosys.vehicle_service.repository;


import com.infosys.vehicle_service.model.UserVehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserVehicleRepository extends JpaRepository<UserVehicle, String> {
}

