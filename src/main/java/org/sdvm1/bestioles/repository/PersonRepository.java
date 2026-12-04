package org.sdvm1.bestioles.repository;

import org.sdvm1.bestioles.model.Person;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PersonRepository extends JpaRepository<Person, Integer> {

    List<Person> findByLastNameOrFirstName (String lastName, String firstName);
    List<Person> findByAgeGreaterThanEqual (Integer age);
    List<Person> findByActiveTrue();

    Page<Person> findByAgeLessThan(Integer age, Pageable pageable);

    @Query("select p from Person p where p.age between :min and :max order by p.age")
    List<Person> findByAgeEntreTriees(@Param("min") Integer min, @Param("max") Integer max);
}
