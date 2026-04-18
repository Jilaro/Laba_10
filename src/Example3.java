import org.json.JSONArray;
import org.json.JSONObject;

import java.io.FileReader;
import java.io.FileWriter;

public class Example3 {

    static String fileName = "example.json";

    public static void main(String[] args) {
        try {
            createJson();

            showAllBooks();

            addBook("Преступление и наказание",
                    "Фёдор Достоевский",
                    1866);

            findByAuthor("Лев Толстой");

            deleteBook("Мастер и Маргарита");

            System.out.println("\nПосле изменений:");
            showAllBooks();

        } catch (Exception e) {
            System.out.println("Ошибка: " + e);
        }
    }

    // создание JSON файла
    public static void createJson() throws Exception {

        JSONObject library = new JSONObject();
        JSONArray books = new JSONArray();

        JSONObject book1 = new JSONObject();
        book1.put("title", "Война и мир");
        book1.put("author", "Лев Толстой");
        book1.put("year", 1869);

        JSONObject book2 = new JSONObject();
        book2.put("title", "Мастер и Маргарита");
        book2.put("author", "Михаил Булгаков");
        book2.put("year", 1967);

        books.put(book1);
        books.put(book2);

        library.put("books", books);

        saveJson(library);

        System.out.println("JSON файл создан");
    }

    // показать все книги
    public static void showAllBooks() throws Exception {

        JSONObject library = loadJson();

        JSONArray books = library.getJSONArray("books");

        for (int i = 0; i < books.length(); i++) {

            JSONObject book = books.getJSONObject(i);

            System.out.println("\nКнига:");
            System.out.println("Название: "
                    + book.getString("title"));
            System.out.println("Автор: "
                    + book.getString("author"));
            System.out.println("Год: "
                    + book.getInt("year"));
        }
    }

    // добавить книгу
    public static void addBook(String title,
                               String author,
                               int year) throws Exception {

        JSONObject library = loadJson();

        JSONArray books = library.getJSONArray("books");

        JSONObject newBook = new JSONObject();

        newBook.put("title", title);
        newBook.put("author", author);
        newBook.put("year", year);

        books.put(newBook);

        saveJson(library);

        System.out.println("\nКнига добавлена");
    }

    // поиск по автору
    public static void findByAuthor(String authorNeed)
            throws Exception {

        JSONObject library = loadJson();

        JSONArray books = library.getJSONArray("books");

        System.out.println(
                "\nПоиск по автору: " + authorNeed);

        for (int i = 0; i < books.length(); i++) {

            JSONObject book =
                    books.getJSONObject(i);

            if (book.getString("author")
                    .equalsIgnoreCase(authorNeed)) {

                System.out.println(
                        book.getString("title"));
            }
        }
    }

    // удалить книгу
    public static void deleteBook(String titleDelete)
            throws Exception {

        JSONObject library = loadJson();

        JSONArray books = library.getJSONArray("books");

        for (int i = 0; i < books.length(); i++) {

            JSONObject book =
                    books.getJSONObject(i);

            if (book.getString("title")
                    .equalsIgnoreCase(titleDelete)) {

                books.remove(i);

                saveJson(library);

                System.out.println(
                        "\nУдалена книга: "
                                + titleDelete);

                return;
            }
        }
    }

    // загрузка JSON
    public static JSONObject loadJson()
            throws Exception {

        FileReader reader =
                new FileReader(fileName);

        StringBuilder text =
                new StringBuilder();

        int symbol;

        while ((symbol = reader.read()) != -1) {
            text.append((char) symbol);
        }

        reader.close();

        return new JSONObject(text.toString());
    }

    // сохранение JSON
    public static void saveJson(JSONObject obj)
            throws Exception {

        FileWriter file =
                new FileWriter(fileName);

        file.write(obj.toString(4));

        file.close();
    }
}