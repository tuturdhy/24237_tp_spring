package com.supnum.tp.exception;

/**
 * Exception levée quand une ressource n'est pas trouvée (404)
 */
public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String resourceName, Long id) {
        super(resourceName + " avec l'id " + id + " introuvable");
    }
}
