package com.henritrip.model;

import java.time.LocalDateTime;
import java.util.List;

public record Guide(
    String id,
    String titre,
    String description,
    String imageCouverture,
    String destination,
    Integer duree,
    LocalDateTime dateCreation,
    LocalDateTime dateModification,
    List<Journee> journees
) {
}
