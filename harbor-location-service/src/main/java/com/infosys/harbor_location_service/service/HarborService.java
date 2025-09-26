package com.infosys.harbor_location_service.service;

import com.infosys.harbor_location_service.dto.HarborDTO;

import java.util.List;

public interface HarborService {

    HarborDTO createHarbor(HarborDTO dto);
    HarborDTO getHarborByCountry(String country);
    List<HarborDTO> getAllHarbors();
    HarborDTO updateHarbor(String country, HarborDTO dto);
    void deleteHarbor(String country);
}

