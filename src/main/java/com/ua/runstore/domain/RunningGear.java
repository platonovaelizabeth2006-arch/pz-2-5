package com.ua.runstore.domain;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "running_gear")
public class RunningGear {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    private String brand;

    @Column(nullable = false)
    private String category;

    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(length = 2000)
    private String description;

    @Column(name = "preview_image_url")
    private String previewImageUrl;

    @ElementCollection
    @CollectionTable(name = "gear_gallery_images", joinColumns = @JoinColumn(name = "gear_id"))
    @Column(name = "image_url")
    @OrderColumn(name = "position")
    private List<String> galleryUrls = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "gear_specifications", joinColumns = @JoinColumn(name = "gear_id"))
    @OrderColumn(name = "position")
    private List<SpecItem> specifications = new ArrayList<>();

    protected RunningGear() {
    }

    public RunningGear(Long id, String title, String brand, String category,
                       BigDecimal price, String description, String previewImageUrl,
                       List<String> galleryUrls, List<SpecItem> specifications) {
        this.id = id;
        this.title = title;
        this.brand = brand;
        this.category = category;
        this.price = price;
        this.description = description;
        this.previewImageUrl = previewImageUrl;
        this.galleryUrls = galleryUrls == null ? new ArrayList<>() : new ArrayList<>(galleryUrls);
        this.specifications = specifications == null ? new ArrayList<>() : new ArrayList<>(specifications);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getPreviewImageUrl() { return previewImageUrl; }
    public void setPreviewImageUrl(String previewImageUrl) { this.previewImageUrl = previewImageUrl; }

    public List<String> getGalleryUrls() { return galleryUrls; }
    public void setGalleryUrls(List<String> galleryUrls) {
        this.galleryUrls = galleryUrls == null ? new ArrayList<>() : new ArrayList<>(galleryUrls);
    }

    public List<SpecItem> getSpecifications() { return specifications; }
    public void setSpecifications(List<SpecItem> specifications) {
        this.specifications = specifications == null ? new ArrayList<>() : new ArrayList<>(specifications);
    }
}
