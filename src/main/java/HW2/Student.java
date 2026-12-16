package HW2;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

public class Student {
    private final String name;
    public List<Book> books;

    @JsonCreator
    public Student(@JsonProperty("name") String name, @JsonProperty ("books") List<Book> books) {
        this.name = name;
        this.books = books;
    }

    public String getName() { return this.name; }

    public String toString() {
        StringBuilder bookTable = new StringBuilder();

        for (Book book : this.books) {
            bookTable.append("\n");
            bookTable.append(book.toString());
        }

        return "Name: " + this.name + bookTable + "\n";
    }
}
