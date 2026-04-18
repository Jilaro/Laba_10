import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.io.FileWriter;

public class Example5 {

    public static void main(String[] args) {

        String url = "https://lenta.ru";
        int attempts = 3;

        while (attempts > 0) {

            try {
                Document doc = Jsoup.connect(url)
                        .userAgent("Mozilla/5.0")
                        .timeout(5000)
                        .get();

                Elements titles = doc.select("a");

                FileWriter writer =
                        new FileWriter("news.txt");

                System.out.println("Новости:\n");

                int count = 0;

                for (int i = 0;
                     i < titles.size() && count < 15;
                     i++) {

                    String text =
                            titles.get(i).text().trim();

                    if (!text.isEmpty()
                            && text.length() > 20) {

                        System.out.println(text);

                        writer.write(text + "\n");

                        count++;
                    }
                }

                writer.close();

                System.out.println(
                        "\nДанные сохранены в news.txt");

                break;

            } catch (Exception e) {

                attempts--;

                System.out.println(
                        "Ошибка подключения. Осталось попыток: "
                                + attempts);

                if (attempts == 0) {
                    System.out.println(
                            "Не удалось подключиться к сайту.");
                }
            }
        }
    }
}