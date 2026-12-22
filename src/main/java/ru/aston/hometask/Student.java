package ru.aston.hometask;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.NonNull;

import java.util.List;

public record Student(String name, List<Book> books) {
    @Override
    public List<Book> books() {
        return List.copyOf(books);
    }

    @JsonCreator
    public Student(@JsonProperty("name") String name, @JsonProperty("books") List<Book> books) {
        this.name = name;
        this.books = List.copyOf(books);
    }

    @Override
    public @NonNull String toString() {
        StringBuilder bookTable = new StringBuilder();

        for (Book book : this.books) {
            bookTable.append("\n");
            bookTable.append(book.toString());
        }

        return "Name: " + this.name + bookTable + "\n";
    }
}
