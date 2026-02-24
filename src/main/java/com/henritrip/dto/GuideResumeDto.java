package com.henritrip.dto;

import com.henritrip.model.Guide;

public record GuideResumeDto(
    String id,
    String titre,
    String description,
    String imageCouverture,
    String destination,
    Integer duree
) {
    public static GuideResumeDto fromGuide(Guide guide) {
        return new GuideResumeDto(
            guide.id(),
            guide.titre(),
            guide.description(),
            guide.imageCouverture(),
            guide.destination(),
            guide.duree()
        );
    }
}
