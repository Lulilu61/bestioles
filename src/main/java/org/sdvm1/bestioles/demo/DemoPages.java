package org.sdvm1.bestioles.demo;

import org.sdvm1.bestioles.model.Animal;
import org.sdvm1.bestioles.model.Person;
import org.sdvm1.bestioles.repository.AnimalRepository;
import org.sdvm1.bestioles.repository.PersonRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

@Component
@Profile("pages")
public class DemoPages implements ApplicationRunner {

    private final PersonRepository personRepository;
    private final AnimalRepository animalRepository;

    public DemoPages(PersonRepository personRepository, AnimalRepository animalRepository){
        this.personRepository=personRepository;
        this.animalRepository=animalRepository;
    }

    @Override
    public void run(ApplicationArguments args) {

        System.out.println(">>> étape 1 · findByAgeLessThan(40, page 0, 2 par page, tri prénom)");
        Page<Person> page1 = personRepository.findByAgeLessThan(40, PageRequest.of(0, 2, Sort.by("firstName")));
        System.out.println("    contenu = " + page1.getContent());
        System.out.println("    pages = " + page1.getTotalPages() + ", éléments = " + page1.getTotalElements());

        System.out.println(">>> étape 2 · findByAgeLessThan(60, page 0, 10 par page)");
        Page<Person> page2 = personRepository.findByAgeLessThan(60, PageRequest.of(0, 10));
        System.out.println("    contenu = " + page2.getContent());
        System.out.println("    pages = " + page2.getTotalPages() + ", éléments = " + page2.getTotalElements());

        System.out.println(">>> étape 3 · findAll(page 1, 2 par page, tri nom)");
        Page<Animal> page3 = animalRepository.findAll(PageRequest.of(1, 2, Sort.by("name")));
        System.out.println("    contenu = " + page3.getContent());
        System.out.println("    pages = " + page3.getTotalPages() + ", éléments = " + page3.getTotalElements());

        System.out.println(">>> étape 4 · findBySpeciesCommonName(Chat, page 0, 2 par page) en Slice");
        Slice<Animal> slice = animalRepository.findBySpeciesCommonName("Chat", PageRequest.of(0, 2));
        System.out.println("    contenu = " + slice.getContent());
        System.out.println("    hasNext = " + slice.hasNext());
    }
}
