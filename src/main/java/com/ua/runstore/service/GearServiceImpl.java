package com.ua.runstore.service;

import com.ua.runstore.domain.RunningGear;
import com.ua.runstore.exception.GearNotFoundException;
import com.ua.runstore.repository.GearRepository;
import com.ua.runstore.service.mapper.GearMapper;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import com.ua.runstore.web.dto.PageDto;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class GearServiceImpl implements GearService {

    private final GearRepository repository;
    private final GearMapper mapper;

    public GearServiceImpl(GearRepository repository, GearMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<GearCardDto> findAll(String category, BigDecimal minPrice, BigDecimal maxPrice, String q) {
        return repository.search(category, minPrice, maxPrice, q).stream()
                .map(mapper::toCardDto)
                .toList();
    }

    @Override
    public PageDto<GearCardDto> searchPage(String category, BigDecimal minPrice, BigDecimal maxPrice, String q, Pageable pageable) {
        return PageDto.from(repository.searchPage(category, minPrice, maxPrice, q, pageable).map(mapper::toCardDto));
    }

    @Override
    public List<GearCardDto> findDiscounted() {
        return repository.findDiscounted().stream()
                .map(mapper::toCardDto)
                .toList();
    }

    @Override
    public PageDto<GearCardDto> findDiscountedPage(Pageable pageable) {
        Pageable effective = pageable.getSort().isSorted()
                ? pageable
                : PageRequest.of(pageable.getPageNumber(), pageable.getPageSize(), Sort.by("price").ascending());
        return PageDto.from(repository.findDiscountedPage(effective).map(mapper::toCardDto));
    }

    @Override
    public long countByCategory(String category) {
        return repository.countByCategory(category);
    }

    @Override
    public List<String> findCategories() {
        return repository.findCategories();
    }

    @Override
    public GearDetailDto findById(Long id) {
        return repository.findById(id)
                .map(mapper::toDetailDto)
                .orElseThrow(() -> new GearNotFoundException(id));
    }

    @Override
    @Transactional
    public GearDetailDto create(GearRequest request) {
        RunningGear created = repository.save(mapper.toDomain(null, request));
        return mapper.toDetailDto(created);
    }

    @Override
    @Transactional
    public GearDetailDto update(Long id, GearRequest request) {
        if (!repository.existsById(id)) {
            throw new GearNotFoundException(id);
        }
        RunningGear updated = repository.save(mapper.toDomain(id, request));
        return mapper.toDetailDto(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new GearNotFoundException(id);
        }
        repository.deleteById(id);
    }
}
