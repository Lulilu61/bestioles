package org.sdvm1.bestioles.repository;

import org.sdvm1.bestioles.model.Species;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface SpeciesRepository extends JpaRepository<Species, Integer> {

    Optional<Species> findFirstByCommonName (String commonName);
    List<Species> findByLatinNameContainingIgnoreCase (String fragment);

    @Query("select s from Species s order by s.commonName")
    List<Species> findAllTrieesParNomCommun();

    @Query("select s from Species s where s.commonName like :motif")
    List<Species> findByCommonNameLike(@Param("motif") String motif);
}
