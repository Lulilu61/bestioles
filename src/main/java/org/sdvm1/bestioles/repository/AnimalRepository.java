package org.sdvm1.bestioles.repository;

import org.sdvm1.bestioles.model.Animal;
import org.sdvm1.bestioles.model.Sex;
import org.sdvm1.bestioles.model.Species;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;

import java.util.Collection;
import java.util.List;

@RepositoryRestResource(path = "animaux", collectionResourceRel = "animaux", itemResourceRel = "animal")
public interface AnimalRepository extends JpaRepository<Animal, Integer> {

    List<Animal> findBySpecies (Species species);
    List<Animal> findBySpeciesCommonName (String commonName);
    List<Animal> findByColorIn (Collection<String> colors);
    long countBySex(Sex sex);

    @RestResource(path = "findBySpeciesCommonNamePagine", rel = "findBySpeciesCommonNamePagine")
    Slice<Animal> findBySpeciesCommonName(String commonName, Pageable pageable);

    @Query(value = "select * from animal where name like concat(:prefixe, '%')", nativeQuery = true)
    List<Animal> findByNameStartingWithNatif(@Param("prefixe") String prefixe);
}
