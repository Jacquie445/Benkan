package com.benkan.api.version;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoint technique qui renvoie le nom et la version de l'API.
 *
 * Ce n'est pas une fonctionnalité métier. Il sert à vérifier
 * rapidement quelle version de l'API tourne, et plus tard à tester la
 * communication entre admin/ ou mobile/ et l'API.
 */
@RestController
@RequestMapping("/api")
public class VersionController {

    private final VersionResponse version;

    /**
     * Spring injecte les valeurs lues dans application.properties.
     * L'objet réponse est construit une seule fois, car ces valeurs ne
     * changent pas pendant l'exécution.
     */
    public VersionController(
            @Value("${spring.application.name}") String name,
            @Value("${benkan.api.version}") String version) {
        this.version = new VersionResponse(name, version);
    }

    /** GET /api/version : renvoie le nom et la version en JSON. */
    @GetMapping("/version")
    public VersionResponse getVersion() {
        return version;
    }
}
