package org.example.service;

import jakarta.validation.Valid;
import org.example.country.CountryEntity;
import org.example.domain.Country;
import org.example.mapper.CountryMapper;
import org.example.repository.CountryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CountryService {

    private final CountryRepository countryRepository;
    private final CountryMapper mapper;
    public CountryService(CountryRepository countryRepository, CountryMapper mapper) {
        this.countryRepository = countryRepository;
        this.mapper = mapper;
    }

    public Country createCountry(Country country) {
        if (countryRepository.existsByCode(country.code())) {
            throw new RuntimeException("Country is exist : " + country.code());
        }

        CountryEntity entity = mapper.toEntity(country);
        CountryEntity saved = countryRepository.save(entity);

        return mapper.toDomain(saved);
    }


    public Country updateCountryName(String code, String newName) {
        CountryEntity entity = countryRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException(
                        "Country with code '" + code + "' not found"
                ));
        entity.setName(newName);

        CountryEntity saved = countryRepository.save(entity);

        return mapper.toDomain(saved);
    }

    public List<Country> getAllCountries() {
        List<CountryEntity> countries = countryRepository.findAll();

        return countries.stream().map(mapper::toDomain).collect(Collectors.toList());
    }
}
