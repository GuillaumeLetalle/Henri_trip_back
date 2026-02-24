package com.henritrip.service;

import com.henritrip.dto.GuideResumeDto;
import com.henritrip.model.Activite;
import com.henritrip.model.Guide;
import com.henritrip.model.Journee;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Locale;
import org.springframework.stereotype.Service;

@Service
public class GuideService {

    private final List<Guide> guides;

    public GuideService() {
        LocalDateTime now = LocalDateTime.now();
        this.guides = List.of(
            buildTokyoGuide(now),
            buildIslandeGuide(now),
            buildLisbonneGuide(now)
        );
    }

    public List<GuideResumeDto> getGuideResumes() {
        return guides.stream()
            .map(GuideResumeDto::fromGuide)
            .toList();
    }

    public Guide getGuideById(String id) {
        String normalizedId = id.toLowerCase(Locale.ROOT);
        return guides.stream()
            .filter(guide -> guide.id().equalsIgnoreCase(normalizedId))
            .findFirst()
            .orElseThrow(() -> new GuideNotFoundException(id));
    }

    private Guide buildTokyoGuide(LocalDateTime now) {
        List<Journee> journees = List.of(
            new Journee(
                "tokyo-jour-1",
                1,
                "Shinjuku et Shibuya",
                "Immersion dans le Tokyo électrique",
                List.of(
                    new Activite(
                        "tokyo-1-1",
                        "Vue panoramique",
                        "Montée à l'observatoire du Metropolitan Government",
                        LocalTime.of(9, 0),
                        LocalTime.of(10, 0),
                        "Shinjuku",
                        1
                    ),
                    new Activite(
                        "tokyo-1-2",
                        "Street food à Omoide Yokocho",
                        "Yakitori et ramen dans les ruelles historiques",
                        LocalTime.of(12, 30),
                        LocalTime.of(14, 0),
                        "Omoide Yokocho",
                        2
                    ),
                    new Activite(
                        "tokyo-1-3",
                        "Traversée de Shibuya",
                        "Crossing iconique et rooftop pour le coucher de soleil",
                        LocalTime.of(17, 0),
                        LocalTime.of(19, 0),
                        "Shibuya Sky",
                        3
                    )
                )
            ),
            new Journee(
                "tokyo-jour-2",
                2,
                "Traditions et pop culture",
                "Contrast entre Asakusa et Akihabara",
                List.of(
                    new Activite(
                        "tokyo-2-1",
                        "Temple Sensō-ji",
                        "Découverte spirituelle et shopping artisanal sur Nakamise",
                        LocalTime.of(8, 30),
                        LocalTime.of(11, 0),
                        "Asakusa",
                        1
                    ),
                    new Activite(
                        "tokyo-2-2",
                        "Pause wagashi",
                        "Pâtisseries japonaises et thé matcha",
                        LocalTime.of(13, 0),
                        LocalTime.of(14, 0),
                        "Kappabashi",
                        2
                    ),
                    new Activite(
                        "tokyo-2-3",
                        "Arcades rétro",
                        "Soirée gaming et maid cafés",
                        LocalTime.of(18, 0),
                        LocalTime.of(21, 0),
                        "Akihabara",
                        3
                    )
                )
            )
        );

        return new Guide(
            "tokyo-essentiel",
            "Tokyo Essentiel",
            "48 heures pour ressentir l'énergie de la capitale japonaise",
            "https://picsum.photos/seed/henritrip-tokyo/800/600",
            "Tokyo, Japon",
            2,
            now.minusDays(25),
            now.minusDays(5),
            journees
        );
    }

    private Guide buildIslandeGuide(LocalDateTime now) {
        List<Journee> journees = List.of(
            new Journee(
                "islande-jour-1",
                1,
                "Cercle d'or",
                "Geysers, cascades et patrimoine viking",
                List.of(
                    new Activite(
                        "islande-1-1",
                        "Thingvellir",
                        "Marche entre les plaques tectoniques",
                        LocalTime.of(9, 30),
                        LocalTime.of(11, 30),
                        "Thingvellir",
                        1
                    ),
                    new Activite(
                        "islande-1-2",
                        "Geysir",
                        "Observation des éruptions de Strokkur",
                        LocalTime.of(12, 30),
                        LocalTime.of(13, 30),
                        "Haukadalur",
                        2
                    ),
                    new Activite(
                        "islande-1-3",
                        "Gullfoss",
                        "Cascades majestueuses et brume arc-en-ciel",
                        LocalTime.of(15, 0),
                        LocalTime.of(16, 30),
                        "Gullfoss",
                        3
                    )
                )
            ),
            new Journee(
                "islande-jour-2",
                2,
                "Côte sud",
                "Lagunes glaciaires et plages noires",
                List.of(
                    new Activite(
                        "islande-2-1",
                        "Seljalandsfoss",
                        "Passage derrière la chute d'eau",
                        LocalTime.of(10, 0),
                        LocalTime.of(11, 0),
                        "Seljalandsfoss",
                        1
                    ),
                    new Activite(
                        "islande-2-2",
                        "Lagune de Jökulsárlón",
                        "Balade en zodiac parmi les icebergs",
                        LocalTime.of(14, 0),
                        LocalTime.of(16, 0),
                        "Jökulsárlón",
                        2
                    ),
                    new Activite(
                        "islande-2-3",
                        "Plage de Reynisfjara",
                        "Colonnes basaltiques au coucher du soleil",
                        LocalTime.of(18, 0),
                        LocalTime.of(19, 30),
                        "Vík í Mýrdal",
                        3
                    )
                )
            )
        );

        return new Guide(
            "islande-roadtrip",
            "Islande Roadtrip",
            "Week-end express à travers les paysages lunaires de l'île",
            "https://picsum.photos/seed/henritrip-islande/800/600",
            "Islande",
            2,
            now.minusDays(40),
            now.minusDays(3),
            journees
        );
    }

    private Guide buildLisbonneGuide(LocalDateTime now) {
        List<Journee> journees = List.of(
            new Journee(
                "lisbonne-jour-1",
                1,
                "Collines historiques",
                "Tram 28, azulejos et miradouros",
                List.of(
                    new Activite(
                        "lisbonne-1-1",
                        "Belvédère Senhora do Monte",
                        "Panorama sur les toits pastel",
                        LocalTime.of(9, 0),
                        LocalTime.of(10, 0),
                        "Graça",
                        1
                    ),
                    new Activite(
                        "lisbonne-1-2",
                        "Tramway 28",
                        "Parcours vintage dans Alfama",
                        LocalTime.of(10, 30),
                        LocalTime.of(12, 0),
                        "Alfama",
                        2
                    ),
                    new Activite(
                        "lisbonne-1-3",
                        "Soirée fado",
                        "Concert intimiste avec dîner aux chandelles",
                        LocalTime.of(20, 0),
                        LocalTime.of(22, 30),
                        "Alfama",
                        3
                    )
                )
            ),
            new Journee(
                "lisbonne-jour-2",
                2,
                "Quartiers créatifs",
                "Belém, LX Factory et coucher de soleil sur le Tage",
                List.of(
                    new Activite(
                        "lisbonne-2-1",
                        "Pastéis de Belém",
                        "Dégustation fraîche sortie du four",
                        LocalTime.of(9, 30),
                        LocalTime.of(10, 30),
                        "Belém",
                        1
                    ),
                    new Activite(
                        "lisbonne-2-2",
                        "LX Factory",
                        "Street art, librairies et concept stores",
                        LocalTime.of(13, 0),
                        LocalTime.of(15, 0),
                        "Alcântara",
                        2
                    ),
                    new Activite(
                        "lisbonne-2-3",
                        "Coucher de soleil à Ribeira das Naus",
                        "Pique-nique urbain face au pont du 25 avril",
                        LocalTime.of(18, 30),
                        LocalTime.of(20, 0),
                        "Baixa",
                        3
                    )
                )
            )
        );

        return new Guide(
            "lisbonne-citybreak",
            "Lisbonne City Break",
            "Un week-end lumineux entre patrimoine et créativité",
            "https://picsum.photos/seed/henritrip-lisbonne/800/600",
            "Lisbonne, Portugal",
            2,
            now.minusDays(12),
            now.minusDays(1),
            journees
        );
    }
}
