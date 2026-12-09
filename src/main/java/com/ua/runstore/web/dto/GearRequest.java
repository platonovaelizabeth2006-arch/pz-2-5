package com.ua.runstore.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.util.List;

public record GearRequest(
        @NotBlank(message = "Назва товару не може бути порожньою")
        String title,
        String brand,
        @NotBlank(message = "Категорія не може бути порожньою")
        String category,
        @NotNull(message = "Ціна обов'язкова")
        @Positive(message = "Ціна має бути більшою за нуль")
        BigDecimal price,
        String description,
        String previewImageUrl,
        List<String> galleryUrls,
        List<SpecItemDto> specifications
) {}
