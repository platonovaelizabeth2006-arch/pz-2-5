package com.ua.runstore.web.dto;

import java.math.BigDecimal;
import java.util.List;

public record GearDetailDto(
        Long id,
        String title,
        String brand,
        String category,
        BigDecimal price,
        String description,
        List<String> galleryUrls,
        List<SpecItemDto> specifications
) {}
