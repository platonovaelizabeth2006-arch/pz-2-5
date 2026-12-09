package com.ua.runstore.exception;

public class GearNotFoundException extends RuntimeException {
    public GearNotFoundException(Long id) {
        super("Спорядження з id=" + id + " не знайдено");
    }
}
