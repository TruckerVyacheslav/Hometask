package HW2;

import org.jspecify.annotations.NonNull;
import java.time.LocalDate;


public record Book(String title, LocalDate releaseDate, int pages) {
    public @NonNull String toString() {
        return "Title: " + this.title + ", release year: " + this.releaseDate + ", total pages: " + this.pages;
    }
}
