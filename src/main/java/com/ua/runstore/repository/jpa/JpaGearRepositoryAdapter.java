package com.ua.runstore.repository.jpa;

import com.ua.runstore.domain.RunningGear;
import com.ua.runstore.repository.GearRepository;
import org.springframework.context.annotation.Primary;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
@Primary
public class JpaGearRepositoryAdapter implements GearRepository {

    private final GearJpaRepository jpa;

    public JpaGearRepositoryAdapter(GearJpaRepository jpa) {
        this.jpa = jpa;
    }

    @Override
    public List<RunningGear> search(String category, BigDecimal minPrice, BigDecimal maxPrice, String q) {
        return jpa.search(toCategoryPattern(category), minPrice, maxPrice, toQueryPattern(q));
    }

    @Override
    public Page<RunningGear> searchPage(String category, BigDecimal minPrice, BigDecimal maxPrice, String q, Pageable pageable) {
        return jpa.searchPage(toCategoryPattern(category), minPrice, maxPrice, toQueryPattern(q), pageable);
    }

    @Override
    public List<RunningGear> findDiscounted() {
        return jpa.findDiscountedFromView();
    }

    @Override
    public Page<RunningGear> findDiscountedPage(Pageable pageable) {
        return jpa.findDiscountedPageFromView(pageable);
    }

    @Override
    public long countByCategory(String category) {
        return jpa.countByCategoryFunction(category);
    }

    @Override
    public List<String> findCategories() {
        return jpa.findDistinctCategories();
    }

    @Override
    public Optional<RunningGear> findById(Long id) {
        return jpa.findById(id);
    }

    @Override
    public boolean existsById(Long id) {
        return jpa.existsById(id);
    }

    @Override
    public RunningGear save(RunningGear gear) {
        return jpa.save(gear);
    }

    @Override
    public void deleteById(Long id) {
        jpa.deleteById(id);
    }

    @Override
    public void deleteAll() {
        jpa.deleteAll();
    }

    @Override
    public long count() {
        return jpa.count();
    }

    private String toCategoryPattern(String category) {
        return (category == null || category.isBlank()) ? null : category.trim().toLowerCase();
    }

    private String toQueryPattern(String q) {
        return (q == null || q.isBlank()) ? null : "%" + q.trim().toLowerCase() + "%";
    }
}
