package ru.aston.hometask;

import org.jspecify.annotations.NonNull;

import java.time.LocalDate;

public record Book(String title, LocalDate releaseDate, int pages) {
    @Override
    public @NonNull String toString() {
        return "Title: " + this.title + ", release year: " + this.releaseDate.getYear() + ", total pages: " + this.pages;
    }
}
