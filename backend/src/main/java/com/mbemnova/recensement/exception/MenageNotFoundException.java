package com.mbemnova.recensement.exception;

public class MenageNotFoundException extends RuntimeException {
    public MenageNotFoundException(Long id) {
        super("Aucun ménage trouvé avec l'identifiant : " + id);
    }
}
