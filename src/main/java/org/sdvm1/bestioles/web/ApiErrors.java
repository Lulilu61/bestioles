package org.sdvm1.bestioles.web;

import org.sdvm1.bestioles.service.AnimalAdopteException;
import org.sdvm1.bestioles.service.AnimalNotFoundException;
import org.springframework.http.*;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.net.URI;
import java.util.Map;
import java.util.TreeMap;

@RestControllerAdvice
public class ApiErrors extends ResponseEntityExceptionHandler {

    private static final String TYPE = "https://bestioles.sebsy.org/erreurs/";

    @ExceptionHandler(AnimalNotFoundException.class)
    public ProblemDetail animalIntrouvable(AnimalNotFoundException e) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
        probleme.setTitle("Animal introuvable");
        probleme.setType(URI.create(TYPE + "animal-introuvable"));
        return probleme;
    }

    @ExceptionHandler(AnimalAdopteException.class)
    public ProblemDetail animalAdopte(AnimalAdopteException e) {
        ProblemDetail probleme = ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
        probleme.setTitle("Animal adopté");
        probleme.setType(URI.create(TYPE + "animal-adopte"));
        return probleme;
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpHeaders headers,
            HttpStatusCode status,
            WebRequest request) {

        ProblemDetail probleme = ex.getBody();
        probleme.setTitle("Données invalides");
        probleme.setType(URI.create(TYPE + "donnees-invalides"));

        Map<String, String> erreurs = new TreeMap<>();
        for (FieldError erreur : ex.getBindingResult().getFieldErrors()) {
            erreurs.putIfAbsent(erreur.getField(), erreur.getDefaultMessage());
        }
        probleme.setProperty("erreurs", erreurs);

        return handleExceptionInternal(ex, probleme, headers, status, request);
    }
}
