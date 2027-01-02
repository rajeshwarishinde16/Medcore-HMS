package com.watchspace.backendapiapplication.titles.dto;

import com.watchspace.backendapiapplication.titles.Title;

public record TitleResponse(
            Long id, String name, String description,
            Integer durationSeconds, String genres,
            String videoAssetUrl, String thumbnailUrl
    ) {
        public static TitleResponse from(Title t) {
            return new TitleResponse(t.getId(), t.getName(), t.getDescription(),
                    t.getDurationSeconds(), t.getGenres(),
                    t.getVideoAssetUrl(), t.getThumbnailUrl());
        }
}
