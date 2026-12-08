package org.sdvm1.bestioles.web;

import org.sdvm1.bestioles.service.AnimalService;
import org.sdvm1.bestioles.service.EspeceDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/especes")
public class EspeceController {

    private final AnimalService service;

    public EspeceController(AnimalService service){
        this.service=service;
    }

    @GetMapping
    public List<EspeceDto> lister(){
        return service.especes();
    }
}
