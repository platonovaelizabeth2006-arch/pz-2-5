package com.ua.runstore.repository.jpa;

import com.ua.runstore.domain.RunningGear;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface GearJpaRepository extends JpaRepository<RunningGear, Long> {

    @Query("""
            SELECT g FROM RunningGear g
            WHERE (:categoryPattern IS NULL OR LOWER(g.category) LIKE CAST(:categoryPattern AS string))
              AND (:minPrice IS NULL OR g.price >= :minPrice)
              AND (:maxPrice IS NULL OR g.price <= :maxPrice)
              AND (:qPattern IS NULL OR LOWER(g.title) LIKE CAST(:qPattern AS string))
            ORDER BY g.id
            """)
    List<RunningGear> search(
            @Param("categoryPattern") String categoryPattern,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("qPattern") String qPattern
    );

    @Query(
            value = """
                    SELECT g FROM RunningGear g
                    WHERE (:categoryPattern IS NULL OR LOWER(g.category) LIKE CAST(:categoryPattern AS string))
                      AND (:minPrice IS NULL OR g.price >= :minPrice)
                      AND (:maxPrice IS NULL OR g.price <= :maxPrice)
                      AND (:qPattern IS NULL OR LOWER(g.title) LIKE CAST(:qPattern AS string))
                    """,
            countQuery = """
                    SELECT COUNT(g) FROM RunningGear g
                    WHERE (:categoryPattern IS NULL OR LOWER(g.category) LIKE CAST(:categoryPattern AS string))
                      AND (:minPrice IS NULL OR g.price >= :minPrice)
                      AND (:maxPrice IS NULL OR g.price <= :maxPrice)
                      AND (:qPattern IS NULL OR LOWER(g.title) LIKE CAST(:qPattern AS string))
                    """
    )
    Page<RunningGear> searchPage(
            @Param("categoryPattern") String categoryPattern,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("qPattern") String qPattern,
            Pageable pageable
    );

    @Query("SELECT DISTINCT g.category FROM RunningGear g WHERE g.category IS NOT NULL ORDER BY g.category")
    List<String> findDistinctCategories();

    @Query(
            value = "SELECT id, title, brand, category, price, NULL AS description, preview_image_url FROM discounted_gear ORDER BY price ASC",
            nativeQuery = true
    )
    List<RunningGear> findDiscountedFromView();

    @Query(
            value = "SELECT id, title, brand, category, price, NULL AS description, preview_image_url FROM discounted_gear",
            countQuery = "SELECT COUNT(*) FROM discounted_gear",
            nativeQuery = true
    )
    Page<RunningGear> findDiscountedPageFromView(Pageable pageable);

    @Query(value = "SELECT count_gear_by_category(:category)", nativeQuery = true)
    long countByCategoryFunction(@Param("category") String category);
}
