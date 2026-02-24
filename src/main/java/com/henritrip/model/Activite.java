package com.henritrip.model;

import java.time.LocalTime;

public record Activite(
    String id,
    String titre,
    String description,
    LocalTime heureDebut,
    LocalTime heureFin,
    String lieu,
    int ordre
) {
}
