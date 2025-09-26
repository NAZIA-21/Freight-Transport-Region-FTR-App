package com.infosys.harbor_location_service.repository;

import com.infosys.harbor_location_service.model.Harbor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HarborRepository extends JpaRepository<Harbor, String> {
}

