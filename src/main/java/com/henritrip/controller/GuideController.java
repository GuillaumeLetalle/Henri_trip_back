package com.henritrip.controller;

import com.henritrip.dto.GuideResumeDto;
import com.henritrip.model.Guide;
import com.henritrip.service.GuideService;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/guides", produces = MediaType.APPLICATION_JSON_VALUE)
public class GuideController {

    private final GuideService guideService;

    public GuideController(GuideService guideService) {
        this.guideService = guideService;
    }

    @GetMapping
    public List<GuideResumeDto> listGuides() {
        return guideService.getGuideResumes();
    }

    @GetMapping("/{id}")
    public Guide getGuide(@PathVariable String id) {
        return guideService.getGuideById(id);
    }
}
