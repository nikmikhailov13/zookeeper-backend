package com.codillas.zookeeper.service;

import com.codillas.zookeeper.dto.AnimalDto;
import com.codillas.zookeeper.dto.CreateAnimalDto;
import com.codillas.zookeeper.mapper.AnimalMapper;
import com.codillas.zookeeper.repository.AnimalRepository;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;
import java.util.Optional;

class AnimalServiceTest {

    @Test
    void testAnimalLifecycle() {
        AnimalRepository repository = new AnimalRepository();
        AnimalMapper mapper = new AnimalMapper();
        AnimalService service = new AnimalService(repository, mapper);

        // 1. Create
        CreateAnimalDto createDto = new CreateAnimalDto("Simba", "Lion", 5);
        AnimalDto created = service.createAnimal(createDto);
        assertNotNull(created.getId());
        assertEquals("Simba", created.getName());

        // 2. Read
        Optional<AnimalDto> found = service.getAnimalById(created.getId());
        assertTrue(found.isPresent());
        assertEquals("Lion", found.get().getType());

        // 3. Update
        CreateAnimalDto updateDto = new CreateAnimalDto("Simba", "Lion", 6);
        Optional<AnimalDto> updated = service.updateAnimal(created.getId(), updateDto);
        assertTrue(updated.isPresent());
        assertEquals(6, updated.get().getAge());

        // 4. List
        List<AnimalDto> all = service.getAllAnimals();
        assertEquals(1, all.size());

        // 5. Delete
        boolean deleted = service.deleteAnimal(created.getId());
        assertTrue(deleted);
        assertFalse(service.getAnimalById(created.getId()).isPresent());
    }
}
