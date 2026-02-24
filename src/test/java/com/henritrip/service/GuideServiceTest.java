package com.henritrip.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.henritrip.model.Guide;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class GuideServiceTest {

    private GuideService guideService;

    @BeforeEach
    void setUp() {
        guideService = new GuideService();
    }

    @Test
    void shouldFindGuideById() {
        Guide guide = guideService.getGuideById("tokyo-essentiel");

        assertThat(guide.titre()).isEqualTo("Tokyo Essentiel");
        assertThat(guide.journees()).hasSizeGreaterThanOrEqualTo(2);
    }

    @Test
    void shouldThrowWhenGuideMissing() {
        assertThatThrownBy(() -> guideService.getGuideById("unknown"))
            .isInstanceOf(GuideNotFoundException.class);
    }
}
