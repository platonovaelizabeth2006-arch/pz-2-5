package com.ua.runstore.web;

import com.ua.runstore.service.GearService;
import com.ua.runstore.web.dto.GearCardDto;
import com.ua.runstore.web.dto.GearDetailDto;
import com.ua.runstore.web.dto.GearRequest;
import com.ua.runstore.web.dto.PageDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/gear")
public class GearController {

    private final GearService gearService;

    public GearController(GearService gearService) {
        this.gearService = gearService;
    }

    @GetMapping
    public List<GearCardDto> list(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) String q) {
        return gearService.findAll(category, minPrice, maxPrice, q);
    }

    @GetMapping("/page")
    public PageDto<GearCardDto> page(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(required = false) String q,
            Pageable pageable) {
        return gearService.searchPage(category, minPrice, maxPrice, q, pageable);
    }

    @GetMapping("/discounted")
    public List<GearCardDto> discounted() {
        return gearService.findDiscounted();
    }

    @GetMapping("/discounted/page")
    public PageDto<GearCardDto> discountedPage(Pageable pageable) {
        return gearService.findDiscountedPage(pageable);
    }

    @GetMapping("/count")
    public Map<String, Object> countByCategory(@RequestParam String category) {
        return Map.of("category", category, "count", gearService.countByCategory(category));
    }

    @GetMapping("/categories")
    public List<String> categories() {
        return gearService.findCategories();
    }

    @GetMapping("/{id}")
    public GearDetailDto getOne(@PathVariable Long id) {
        return gearService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public GearDetailDto create(@Valid @RequestBody GearRequest request) {
        return gearService.create(request);
    }

    @PutMapping("/{id}")
    public GearDetailDto update(@PathVariable Long id, @Valid @RequestBody GearRequest request) {
        return gearService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        gearService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
