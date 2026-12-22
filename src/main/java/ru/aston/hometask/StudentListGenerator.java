package ru.aston.hometask;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class StudentListGenerator {
    private static final String[] NAMES = {"Антон", "Вика", "Николай", "Дима", "Астемир", "Настя", "Руслан", "Вячеслав"};
    private final List<Book> books;
    private static final String[][] BOOK_DATA = {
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
    private static final int MIN_BOOKS = 5;
    private static final int MAX_BOOKS = 10;
    private static final int STANDARD_MONTH = 1;
    private static final int STANDARD_DAY = 1;
    private static final int GENERATED_STUDENTS_COUNT = 7;

    public StudentListGenerator() {
        books = new ArrayList<>();
        for (String[] book : BOOK_DATA) {
            String name = book[0];
            LocalDate date = LocalDate.of(Integer.parseInt(book[1]), STANDARD_MONTH, STANDARD_DAY);
            int pages = Integer.parseInt(book[2]);
            books.add(new Book(name, date, pages));
        }
    }

    private Student generateStudent() {
        Random rnd = new Random();
        int booksNum = rnd.nextInt(MIN_BOOKS, MAX_BOOKS);
        Collections.shuffle(books);
        List<Book> studentBooks = new ArrayList<>(List.copyOf(books.subList(0, booksNum)));


        return new Student(NAMES[rnd.nextInt(NAMES.length)], studentBooks);
    }

    public List<Student> generateStudentList() {
        List<Student> students = new ArrayList<>();
        for (int i = 0; i < GENERATED_STUDENTS_COUNT; i++) {
            students.add(generateStudent());
        }

        return students;
    }
}
