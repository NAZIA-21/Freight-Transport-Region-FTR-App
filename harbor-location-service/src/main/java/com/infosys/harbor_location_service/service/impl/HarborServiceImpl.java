package com.infosys.harbor_location_service.service.impl;

import com.infosys.harbor_location_service.dto.HarborDTO;
import com.infosys.harbor_location_service.exception.ResourceNotFoundException;
import com.infosys.harbor_location_service.model.Harbor;
import com.infosys.harbor_location_service.repository.HarborRepository;
import com.infosys.harbor_location_service.service.HarborService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class HarborServiceImpl implements HarborService {

    @Autowired
    private HarborRepository harborRepository;

    @Override
    public HarborDTO createHarbor(HarborDTO dto) {
        Harbor harbor = new Harbor();
        BeanUtils.copyProperties(dto, harbor);
        harborRepository.save(harbor);
        return toDTO(harbor);
    }

    @Override
    public HarborDTO getHarborByCountry(String country) {
        Harbor harbor = harborRepository.findById(country)
                .orElseThrow(() -> new ResourceNotFoundException("Harbor not found for country: " + country));
        return toDTO(harbor);
    }

    @Override
    public List<HarborDTO> getAllHarbors() {
        return harborRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public HarborDTO updateHarbor(String country, HarborDTO dto) {
        Harbor existing = harborRepository.findById(country)
                .orElseThrow(() -> new ResourceNotFoundException("Harbor not found for country: " + country));
        BeanUtils.copyProperties(dto, existing);
        existing.setCountry(country);
        harborRepository.save(existing);
        return toDTO(existing);
    }

    @Override
    public void deleteHarbor(String country) {
        if (!harborRepository.existsById(country)) {
            throw new ResourceNotFoundException("Harbor not found for country: " + country);
        }
        harborRepository.deleteById(country);
    }

    private HarborDTO toDTO(Harbor harbor) {
        HarborDTO dto = new HarborDTO();
        BeanUtils.copyProperties(harbor, dto);
        return dto;
    }
}

