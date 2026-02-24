package com.henritrip.model;

import java.util.List;

public record Journee(
    String id,
    int numeroJour,
    String titre,
    String description,
    List<Activite> activites
) {
}
