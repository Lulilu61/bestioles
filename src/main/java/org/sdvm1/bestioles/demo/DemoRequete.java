package org.sdvm1.bestioles.demo;

import org.sdvm1.bestioles.model.Sex;
import org.sdvm1.bestioles.model.Species;
import org.sdvm1.bestioles.repository.AnimalRepository;
import org.sdvm1.bestioles.repository.PersonRepository;
import org.sdvm1.bestioles.repository.RoleRepository;
import org.sdvm1.bestioles.repository.SpeciesRepository;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@Profile("requetes")
public class DemoRequete implements ApplicationRunner {

    private final AnimalRepository animalRepository;
    private final PersonRepository personRepository;
    private final RoleRepository roleRepository;
    private final SpeciesRepository speciesRepository;

    public DemoRequete(AnimalRepository animalRepository, PersonRepository personRepository, RoleRepository roleRepository, SpeciesRepository speciesRepository) {
        this.animalRepository = animalRepository;
        this.personRepository = personRepository;
        this.roleRepository = roleRepository;
        this.speciesRepository = speciesRepository;
    }


    @Override
    public void run(ApplicationArguments args) throws Exception {

        // ---Species---
        Optional<Species> chat = speciesRepository.findFirstByCommonName("Chat");
        System.out.println(">>> findFirstByCommonName(Chat) = " + chat);

        System.out.println(">>> findByLatinNameContainingIgnoreCase(LUPUS) = "
                + speciesRepository.findByLatinNameContainingIgnoreCase("LUPUS"));

        //---Person---
        System.out.println(">>> findByLastNameOrFirstName(Martin, Karim) = "
                + personRepository.findByLastNameOrFirstName("Martin", "Karim"));

        System.out.println(">>> findByAgeGreaterThanEqual(30) = "
                + personRepository.findByAgeGreaterThanEqual(30));

        System.out.println(">>> findByActiveTrue() = "
                + personRepository.findByActiveTrue());

        // --- Animal ---
        Species especeChat = chat.orElseThrow();
        System.out.println(">>> findBySpecies(Chat) = "
                + animalRepository.findBySpecies(especeChat));

        System.out.println(">>> findBySpeciesCommonName(Lapin) = "
                + animalRepository.findBySpeciesCommonName("Lapin"));

        System.out.println(">>> findByColorIn([Roux, Gris]) = "
                + animalRepository.findByColorIn(List.of("Roux", "Gris")));

        System.out.println(">>> countBySex(F) = "
                + animalRepository.countBySex(Sex.F));

        System.out.println(">>> findAllTrieesParNomCommun() = "
                + speciesRepository.findAllTrieesParNomCommun());

        System.out.println(">>> findByCommonNameLike(C%) = "
                + speciesRepository.findByCommonNameLike("C%"));

        System.out.println(">>> findByAgeEntreTriees(25, 40) = "
                + personRepository.findByAgeEntreTriees(25, 40));

        System.out.println(">>> findByNameStartingWithNatif(Ca) = "
                + animalRepository.findByNameStartingWithNatif("Ca"));
    }
}
