import java.io.FileWriter;

public class Example4 {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("example.html");

            writer.write("<html><head>");
            writer.write("<meta charset='UTF-8'>");
            writer.write("<title>Библиотека</title>");
            writer.write("</head><body>");

            writer.write("<h1>Список книг</h1>");
            writer.write("<ul>");
            writer.write("<li>Война и мир</li>");
            writer.write("<li>Мастер и Маргарита</li>");
            writer.write("</ul>");

            writer.write("</body></html>");

            writer.close();

            System.out.println("HTML файл создан");

        } catch (Exception e) {
            System.out.println("Ошибка: " + e);
        }
    }
}