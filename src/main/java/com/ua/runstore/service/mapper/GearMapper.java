package com.ua.runstore.service.mapper;

import com.ua.runstore.domain.RunningGear;
import com.ua.runstore.domain.SpecItem;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import com.ua.runstore.web.dto.SpecItemDto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class GearMapper {

    public GearCardDto toCardDto(RunningGear gear) {
        return new GearCardDto(
                gear.getId(),
                gear.getTitle(),
                gear.getBrand(),
                gear.getPrice(),
                gear.getPreviewImageUrl()
        );
    }

    public GearDetailDto toDetailDto(RunningGear gear) {
        List<String> gallery = gear.getGalleryUrls() == null
                ? List.of()
                : List.copyOf(gear.getGalleryUrls());

        List<SpecItemDto> specs = gear.getSpecifications() == null
                ? List.of()
                : gear.getSpecifications().stream()
                        .map(s -> new SpecItemDto(s.getTitle(), s.getValue()))
                        .toList();

        return new GearDetailDto(
                gear.getId(),
                gear.getTitle(),
                gear.getBrand(),
                gear.getCategory(),
                gear.getPrice(),
                gear.getDescription(),
                gallery,
                specs
        );
    }

    public RunningGear toDomain(Long id, GearRequest request) {
        List<SpecItem> specs = request.specifications() == null
                ? List.of()
                : request.specifications().stream()
                        .map(s -> new SpecItem(s.title(), s.value()))
                        .toList();

        return new RunningGear(
                id,
                request.title(),
                request.brand(),
                request.category(),
                request.price(),
                request.description(),
                request.previewImageUrl(),
                request.galleryUrls() == null ? List.of() : List.copyOf(request.galleryUrls()),
                specs
        );
    }
}
