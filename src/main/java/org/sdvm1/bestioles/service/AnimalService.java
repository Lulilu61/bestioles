package org.sdvm1.bestioles.service;

import org.sdvm1.bestioles.model.Animal;
import org.sdvm1.bestioles.repository.AnimalRepository;
import org.sdvm1.bestioles.repository.SpeciesRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class AnimalService {

    private final AnimalRepository animals;
    private final SpeciesRepository species;

    public AnimalService(AnimalRepository animals, SpeciesRepository species) {
        this.animals = animals;
        this.species = species;
    }

    public Page<AnimalDto> lister(Pageable pageable) {
        return animals.findAll(pageable).map(AnimalDto::of);
    }

    public AnimalDto trouver(Integer id) {
        return animals.findById(id)
                .map(AnimalDto::of)
                .orElseThrow(() -> new AnimalNotFoundException(id));
    }

    public List<EspeceDto> especes() {
        return species.findAll(Sort.by("commonName")).stream()
                .map(EspeceDto::of)
                .toList();
    }

    @Transactional
    public AnimalDto creer(AnimalForm form) {
        Animal animal = new Animal(form.name(), form.sex(), form.color(),
                species.getReferenceById(form.especeId()));
        return AnimalDto.of(animals.save(animal));
    }

    @Transactional
    public AnimalDto modifier(Integer id, AnimalForm form) {
        Animal animal = animals.findById(id)
                .orElseThrow(() -> new AnimalNotFoundException(id));
        animal.modifier(form.name(), form.sex(), form.color(),
                species.getReferenceById(form.especeId()));
        return AnimalDto.of(animal);
    }

    @Transactional
    public void supprimer(Integer id) {
        Animal animal = animals.findById(id)
                .orElseThrow(() -> new AnimalNotFoundException(id));
        if (animals.aUnProprietaire(id)) {
            throw new AnimalAdopteException(animal.getName());
        }
        animals.delete(animal);
    }

}