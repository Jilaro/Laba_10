import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.*;

import java.io.File;

public class Example2 {

    static String fileName = "example.xml";

    public static void main(String[] args) {
        try {
            showAllBooks();

            findByAuthor("Лев Толстой");

            findByYear("1869");

            deleteBook("Мастер и Маргарита");

            System.out.println("\nПосле удаления:");
            showAllBooks();

        } catch (Exception e) {
            System.out.println("Ошибка: " + e);
        }
    }

    // вывести все книги
    public static void showAllBooks() throws Exception {

        Document doc = loadDocument();

        System.out.println("Корневой элемент: "
                + doc.getDocumentElement().getNodeName());

        NodeList nodeList = doc.getElementsByTagName("book");

        for (int i = 0; i < nodeList.getLength(); i++) {

            Element element = (Element) nodeList.item(i);

            String title =
                    element.getElementsByTagName("title")
                            .item(0).getTextContent();

            String author =
                    element.getElementsByTagName("author")
                            .item(0).getTextContent();

            String year =
                    element.getElementsByTagName("year")
                            .item(0).getTextContent();

            System.out.println("\nКнига:");
            System.out.println("Название: " + title);
            System.out.println("Автор: " + author);
            System.out.println("Год: " + year);
        }
    }

    // поиск по автору
    public static void findByAuthor(String authorNeed)
            throws Exception {

        Document doc = loadDocument();

        NodeList nodeList = doc.getElementsByTagName("book");

        System.out.println("\nПоиск по автору: " + authorNeed);

        for (int i = 0; i < nodeList.getLength(); i++) {

            Element element = (Element) nodeList.item(i);

            String author =
                    element.getElementsByTagName("author")
                            .item(0).getTextContent();

            if (author.equalsIgnoreCase(authorNeed)) {

                String title =
                        element.getElementsByTagName("title")
                                .item(0).getTextContent();

                System.out.println(title);
            }
        }
    }

    // поиск по году
    public static void findByYear(String yearNeed)
            throws Exception {

        Document doc = loadDocument();

        NodeList nodeList = doc.getElementsByTagName("book");

        System.out.println("\nПоиск по году: " + yearNeed);

        for (int i = 0; i < nodeList.getLength(); i++) {

            Element element = (Element) nodeList.item(i);

            String year =
                    element.getElementsByTagName("year")
                            .item(0).getTextContent();

            if (year.equals(yearNeed)) {

                String title =
                        element.getElementsByTagName("title")
                                .item(0).getTextContent();

                System.out.println(title);
            }
        }
    }

    // удалить книгу
    public static void deleteBook(String titleDelete)
            throws Exception {

        Document doc = loadDocument();

        NodeList nodeList = doc.getElementsByTagName("book");

        for (int i = 0; i < nodeList.getLength(); i++) {

            Element element = (Element) nodeList.item(i);

            String title =
                    element.getElementsByTagName("title")
                            .item(0).getTextContent();

            if (title.equalsIgnoreCase(titleDelete)) {

                element.getParentNode()
                        .removeChild(element);

                saveDocument(doc);

                System.out.println(
                        "\nУдалена книга: " + titleDelete);

                return;
            }
        }
    }

    // загрузка XML
    public static Document loadDocument()
            throws Exception {

        File file = new File(fileName);

        DocumentBuilderFactory factory =
                DocumentBuilderFactory.newInstance();

        DocumentBuilder builder =
                factory.newDocumentBuilder();

        return builder.parse(file);
    }

    // сохранение XML
    public static void saveDocument(Document doc)
            throws Exception {

        Transformer transformer =
                TransformerFactory.newInstance()
                        .newTransformer();

        transformer.setOutputProperty(
                OutputKeys.INDENT, "yes");

        transformer.setOutputProperty(
                "{http://xml.apache.org/xslt}indent-amount",
                "4");

        transformer.transform(
                new DOMSource(doc),
                new StreamResult(new File(fileName))
        );
    }
}