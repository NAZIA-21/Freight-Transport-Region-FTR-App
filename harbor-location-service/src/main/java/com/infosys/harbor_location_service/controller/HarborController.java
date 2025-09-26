package com.infosys.harbor_location_service.controller;

import com.infosys.harbor_location_service.dto.HarborDTO;
import com.infosys.harbor_location_service.service.HarborService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/harbors")
public class HarborController {

    @Autowired
    private HarborService harborService;

    @PostMapping
    public HarborDTO create(@Valid @RequestBody HarborDTO dto) {
        return harborService.createHarbor(dto);
    }

    @GetMapping("/{country}")
    public HarborDTO getByCountry(@PathVariable String country) {
        return harborService.getHarborByCountry(country);
    }

    @GetMapping
    public List<HarborDTO> getAll() {
        return harborService.getAllHarbors();
    }

    @PutMapping("/{country}")
    public HarborDTO update(@PathVariable String country, @Valid @RequestBody HarborDTO dto) {
        return harborService.updateHarbor(country, dto);
    }

    @DeleteMapping("/{country}")
    public void delete(@PathVariable String country) {
        harborService.deleteHarbor(country);
    }
}

