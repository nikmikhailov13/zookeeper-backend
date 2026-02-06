package com.codillas.zookeeper.mapper;

import com.codillas.zookeeper.dto.AnimalDto;
import com.codillas.zookeeper.dto.CreateAnimalDto;
import com.codillas.zookeeper.model.Animal;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class AnimalMapper {

    public AnimalDto toDto(Animal animal) {
        return new AnimalDto(
                animal.getId(),
                animal.getName(),
                animal.getType(),
                animal.getAge());
    }

    public Animal toEntity(CreateAnimalDto dto) {
        return new Animal(
                UUID.randomUUID().toString(),
                dto.getName(),
                dto.getType(),
                dto.getAge());
    }
}
