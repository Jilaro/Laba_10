import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.*;

import java.io.File;

public class Example1 {

    static String fileName = "example.xml";

    public static void main(String[] args) {
        try {
            createXml();

            addBook("Преступление и наказание", "Фёдор Достоевский", "1866");

            findByAuthor("Лев Толстой");

            deleteBook("Мастер и Маргарита");

        } catch (Exception e) {
            System.out.println("Ошибка: " + e);
        }
    }

    // создание XML файла
    public static void createXml() throws Exception {

        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();

        Document doc = builder.newDocument();

        Element root = doc.createElement("library");
        doc.appendChild(root);

        createBook(doc, root,
                "Война и мир",
                "Лев Толстой",
                "1869");

        createBook(doc, root,
                "Мастер и Маргарита",
                "Михаил Булгаков",
                "1967");

        saveDocument(doc);

        System.out.println("XML файл создан");
    }

    // создание одной книги
    public static void createBook(Document doc, Element root,
                                  String titleText,
                                  String authorText,
                                  String yearText) {

        Element book = doc.createElement("book");

        Element title = doc.createElement("title");
        title.appendChild(doc.createTextNode(titleText));
        book.appendChild(title);

        Element author = doc.createElement("author");
        author.appendChild(doc.createTextNode(authorText));
        book.appendChild(author);

        Element year = doc.createElement("year");
        year.appendChild(doc.createTextNode(yearText));
        book.appendChild(year);

        root.appendChild(book);
    }

    // добавить книгу
    public static void addBook(String titleText,
                               String authorText,
                               String yearText) throws Exception {

        Document doc = loadDocument();

        Element root = doc.getDocumentElement();

        createBook(doc, root, titleText, authorText, yearText);

        saveDocument(doc);

        System.out.println("Книга добавлена");
    }

    // поиск по автору
    public static void findByAuthor(String authorName) throws Exception {

        Document doc = loadDocument();

        NodeList books = doc.getElementsByTagName("book");

        System.out.println("Найденные книги:");

        for (int i = 0; i < books.getLength(); i++) {

            Element book = (Element) books.item(i);

            String author =
                    book.getElementsByTagName("author")
                            .item(0)
                            .getTextContent();

            if (author.equalsIgnoreCase(authorName)) {

                String title =
                        book.getElementsByTagName("title")
                                .item(0)
                                .getTextContent();

                System.out.println(title);
            }
        }
    }

    // удалить книгу по названию
    public static void deleteBook(String titleName) throws Exception {

        Document doc = loadDocument();

        NodeList books = doc.getElementsByTagName("book");

        for (int i = 0; i < books.getLength(); i++) {

            Element book = (Element) books.item(i);

            String title =
                    book.getElementsByTagName("title")
                            .item(0)
                            .getTextContent();

            if (title.equalsIgnoreCase(titleName)) {

                book.getParentNode().removeChild(book);

                saveDocument(doc);

                System.out.println("Книга удалена");

                return;
            }
        }
    }

    // загрузка XML
    public static Document loadDocument() throws Exception {

        File file = new File(fileName);

        DocumentBuilderFactory factory =
                DocumentBuilderFactory.newInstance();

        DocumentBuilder builder =
                factory.newDocumentBuilder();

        return builder.parse(file);
    }

    // сохранение XML
    public static void saveDocument(Document doc) throws Exception {

        Transformer transformer =
                TransformerFactory.newInstance()
                        .newTransformer();

        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(
                "{http://xml.apache.org/xslt}indent-amount",
                "4"
        );

        DOMSource source = new DOMSource(doc);
        StreamResult result =
                new StreamResult(new File(fileName));

        transformer.transform(source, result);
    }
}