package org.example.controller;

import jakarta.validation.Valid;
import org.example.domain.Country;
import org.example.domain.UpdateCountryNameRequest;
import org.example.service.CountryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/country")
public class CountryController {

    private static final Logger log = LoggerFactory.getLogger(CountryController.class);

    private final CountryService countryService;

    public CountryController(CountryService countryService) {
        this.countryService = countryService;
    }

    @GetMapping
    public ResponseEntity<List<Country>> getCountries(){
        log.info("Called getCountries");
        return ResponseEntity.ok(countryService.getAllCountries());
    }

    @PostMapping
    public ResponseEntity<Country> createCountry(
            @RequestBody @Valid Country country
    ){
        log.info("Called createCountry");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(countryService.createCountry(country));
    }

    @PatchMapping("/{code}")
    public ResponseEntity<Country> updateCountryName(
            @PathVariable String code,
            @RequestBody @Valid UpdateCountryNameRequest request
    ) {
        log.info("Called updateCountryName");
        return ResponseEntity.ok(
                countryService.updateCountryName(code, request.name())
        );
    }
}
