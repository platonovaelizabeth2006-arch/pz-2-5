package com.ua.runstore.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class SpecItem {

    @Column(name = "spec_title", nullable = false)
    private String title;

    @Column(name = "spec_value", nullable = false)
    private String value;

    protected SpecItem() {
    }

    public SpecItem(String title, String value) {
        this.title = title;
        this.value = value;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }
}
