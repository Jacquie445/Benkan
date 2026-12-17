package com.benkan.api.version;

/**
 * Réponse de l'endpoint GET /api/version.
 *
 * Un "record" Java est une classe immuable qui ne fait que porter des
 * données. Spring la convertit automatiquement en JSON, par exemple :
 * {"name":"api","version":"0.0.1-SNAPSHOT"}
 *
 * @param name    nom de l'application (propriété spring.application.name)
 * @param version version de l'API (balise version du pom.xml)
 */
public record VersionResponse(String name, String version) {
}
