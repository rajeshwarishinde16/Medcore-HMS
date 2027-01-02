package com.watchspace.backendapiapplication.titles;

import com.watchspace.backendapiapplication.titles.dto.TitleResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/titles")
@RequiredArgsConstructor
public class TitleController {

        private final TitleService titleService;

        @GetMapping
        public List<TitleResponse> getAllTitles() {
            return titleService.getAllTitles();
        }
}
