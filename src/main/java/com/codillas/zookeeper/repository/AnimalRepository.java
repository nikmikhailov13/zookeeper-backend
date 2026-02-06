package com.codillas.zookeeper.repository;

import com.codillas.zookeeper.model.Animal;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class AnimalRepository {
    private final Map<String, Animal> storage = new HashMap<>();

    public List<Animal> findAll() {
        return new ArrayList<>(storage.values());
    }

    public Optional<Animal> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Animal save(Animal animal) {
        storage.put(animal.getId(), animal);
        return animal;
    }

    public void deleteById(String id) {
        storage.remove(id);
    }

    public boolean existsById(String id) {
        return storage.containsKey(id);
    }
}
