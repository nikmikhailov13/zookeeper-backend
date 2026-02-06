package com.codillas.zookeeper.service;

import com.codillas.zookeeper.dto.AnimalDto;
import com.codillas.zookeeper.dto.CreateAnimalDto;
import com.codillas.zookeeper.mapper.AnimalMapper;
import com.codillas.zookeeper.model.Animal;
import com.codillas.zookeeper.repository.AnimalRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class AnimalService {

    private final AnimalRepository animalRepository;
    private final AnimalMapper animalMapper;

    public AnimalService(AnimalRepository animalRepository, AnimalMapper animalMapper) {
        this.animalRepository = animalRepository;
        this.animalMapper = animalMapper;
    }

    public List<AnimalDto> getAllAnimals() {
        return animalRepository.findAll().stream()
                .map(animalMapper::toDto)
                .collect(Collectors.toList());
    }

    public Optional<AnimalDto> getAnimalById(String id) {
        return animalRepository.findById(id).map(animalMapper::toDto);
    }

    public AnimalDto createAnimal(CreateAnimalDto createAnimalDto) {
        Animal animal = animalMapper.toEntity(createAnimalDto);
        Animal savedAnimal = animalRepository.save(animal);
        return animalMapper.toDto(savedAnimal);
    }

    public Optional<AnimalDto> updateAnimal(String id, CreateAnimalDto createAnimalDto) {
        Optional<Animal> existingAnimalOpt = animalRepository.findById(id);
        if (existingAnimalOpt.isPresent()) {
            Animal existingAnimal = existingAnimalOpt.get();
            existingAnimal.setName(createAnimalDto.getName());
            existingAnimal.setType(createAnimalDto.getType());
            existingAnimal.setAge(createAnimalDto.getAge());
            animalRepository.save(existingAnimal);
            return Optional.of(animalMapper.toDto(existingAnimal));
        }
        return Optional.empty();
    }

    public boolean deleteAnimal(String id) {
        if (animalRepository.existsById(id)) {
            animalRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
