package com.ua.runstore.service;

import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import com.ua.runstore.web.dto.PageDto;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface GearService {
    List<GearCardDto> findAll(String category, BigDecimal minPrice, BigDecimal maxPrice, String q);
    PageDto<GearCardDto> searchPage(String category, BigDecimal minPrice, BigDecimal maxPrice, String q, Pageable pageable);
    List<GearCardDto> findDiscounted();
    PageDto<GearCardDto> findDiscountedPage(Pageable pageable);
    long countByCategory(String category);
    List<String> findCategories();
    GearDetailDto findById(Long id);
    GearDetailDto create(GearRequest request);
    GearDetailDto update(Long id, GearRequest request);
    void delete(Long id);
}
