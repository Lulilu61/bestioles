package org.sdvm1.bestioles.service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.sdvm1.bestioles.model.Sex;

public record AnimalForm(
        @NotBlank String name,
        @NotNull Sex sex,
        String color,
        @NotNull Integer especeId
        ) {
}
