package org.sdvm1.bestioles.service;

import org.sdvm1.bestioles.model.Species;

public record EspeceDto(Integer id, String commonName, String latinName) {

    public static EspeceDto of (Species species){
        return new EspeceDto(
                species.getId(),
                species.getCommonName(),
                species.getLatinName()
                );
    }
}
