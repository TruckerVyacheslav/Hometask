package HW2;

import java.time.LocalDate;
import java.util.*;

public class StudentListGenerator {
    private final String[] names = {"Антон", "Вика", "Николай", "Дима", "Астемир", "Настя", "Руслан", "Вячеслав"};
    private final ArrayList<Book> books;

    public StudentListGenerator() {
        String[][] bookData = {
                {"1984", "1949", "328"},
                {"Мастер и Маргарита", "1967", "480"},
                {"Преступление и наказание", "1866", "672"},
                {"Война и мир", "1869", "1300"},
                {"Гарри Поттер и философский камень", "1997", "432"},
                {"Властелин колец", "1954", "1178"},
                {"Три товарища", "1936", "480"},
                {"Маленький принц", "1943", "96"},
                {"Шерлок Холмс: Собака Баскервилей", "1902", "256"},
                {"Отверженные", "1862", "1463"},
                {"Граф Монте-Кристо", "1844", "1243"},
                {"Двенадцать стульев", "1928", "448"},
                {"Пикник на обочине", "1972", "224"},
                {"Цветы для Элджернона", "1966", "320"},
                {"451 градус по Фаренгейту", "1953", "256"},
                {"Собачье сердце", "1925", "160"},
                {"Голодные игры", "2008", "384"},
                {"Марсианин", "2011", "384"}
        };

        books = new ArrayList<>();
        for (String[] bookDatum : bookData) {
            String name = bookDatum[0];
            LocalDate date = LocalDate.of(Integer.parseInt(bookDatum[1]), 1, 1);
            int pages = Integer.parseInt(bookDatum[2]);
            books.add(new Book(name, date, pages));
        }
    }

    private Student GenerateStudent() {
        Random rnd = new Random();
        int booksNum = rnd.nextInt(5, 10);
        Collections.shuffle(books);
        ArrayList<Book> studentBooks = new ArrayList<>(List.copyOf(books.subList(0, booksNum)));


        return new Student(names[rnd.nextInt(names.length)], studentBooks);
    }

    public ArrayList<Student> GenerateStudentList() {
        ArrayList<Student> students = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            students.add(GenerateStudent());
        }

        return students;
    }
}
