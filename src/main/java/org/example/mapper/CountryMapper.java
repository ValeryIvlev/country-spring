package org.example.mapper;


import org.example.country.CountryEntity;
import org.example.domain.Country;
import org.springframework.stereotype.Component;

@Component
public class CountryMapper {

    public Country toDomain(CountryEntity entity) {
        return new Country(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getCoordinates()
        );
    }

    public CountryEntity toEntity(Country country) {
        CountryEntity entity = new CountryEntity();
        entity.setName(country.name());
        entity.setCode(country.code());
        entity.setCoordinates(country.coordinates());
        return entity;
    }
}
