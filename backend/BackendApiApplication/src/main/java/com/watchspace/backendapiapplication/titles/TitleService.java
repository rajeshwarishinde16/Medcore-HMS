package com.watchspace.backendapiapplication.titles;

import com.watchspace.backendapiapplication.titles.dto.TitleResponse;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TitleService {

    private final TitleRepository titleRepository;

    public List<TitleResponse> getAllTitles() {
        return titleRepository.findAll().stream()
                .map(TitleResponse::from)
                .toList();
    }
}
