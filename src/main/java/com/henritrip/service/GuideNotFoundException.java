package com.henritrip.service;

public class GuideNotFoundException extends RuntimeException {

    public GuideNotFoundException(String guideId) {
        super("Guide avec l'identifiant '%s' introuvable".formatted(guideId));
    }
}
