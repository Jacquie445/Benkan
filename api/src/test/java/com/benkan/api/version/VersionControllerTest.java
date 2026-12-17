package com.benkan.api.version;

import static org.hamcrest.Matchers.not;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Test de l'endpoint GET /api/version.
 *
 * @WebMvcTest démarre seulement la couche web (le contrôleur), sans
 * le reste de l'application : le test est rapide. MockMvc simule une
 * requête HTTP sans ouvrir de vrai port réseau.
 */
@WebMvcTest(VersionController.class)
class VersionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void renvoieLeNomEtLaVersionEnJson() throws Exception {
        mockMvc.perform(get("/api/version"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.name").value("api"))
                // La version doit exister et avoir été remplacée par
                // celle du pom.xml : le texte brut "@project.version@"
                // voudrait dire que le filtrage n'a pas fonctionné.
                .andExpect(jsonPath("$.version").isNotEmpty())
                .andExpect(jsonPath("$.version").value(not("@project.version@")));
    }
}
