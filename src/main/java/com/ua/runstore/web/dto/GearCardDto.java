package com.ua.runstore.web.dto;

import java.math.BigDecimal;

public record GearCardDto(
        Long id,
        String title,
        String brand,
        BigDecimal price,
        String previewImageUrl
) {}
