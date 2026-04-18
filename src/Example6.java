import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.File;

public class Example6 {

    static String fileName = "example.xlsx";

    public static void main(String[] args) {

        try {
            createExcel();
            readExcel();

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    // создание файла
    public static void createExcel() throws Exception {

        Workbook workbook = new XSSFWorkbook();

        Sheet sheet = workbook.createSheet("Books");

        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("Название");
        header.createCell(1).setCellValue("Автор");
        header.createCell(2).setCellValue("Год");

        Row row1 = sheet.createRow(1);
        row1.createCell(0).setCellValue("Война и мир");
        row1.createCell(1).setCellValue("Лев Толстой");
        row1.createCell(2).setCellValue(1869);

        Row row2 = sheet.createRow(2);
        row2.createCell(0).setCellValue("Мастер и Маргарита");
        row2.createCell(1).setCellValue("Михаил Булгаков");
        row2.createCell(2).setCellValue(1967);

        FileOutputStream out =
                new FileOutputStream(fileName);

        workbook.write(out);

        out.close();
        workbook.close();

        System.out.println("Excel файл создан");
    }

    // чтение файла
    public static void readExcel() {

        try {

            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("Файл не найден");
                return;
            }

            FileInputStream in =
                    new FileInputStream(file);

            Workbook workbook =
                    new XSSFWorkbook(in);

            Sheet sheet =
                    workbook.getSheet("Books");

            if (sheet == null) {
                System.out.println("Лист Books отсутствует");
                workbook.close();
                return;
            }

            System.out.println("\nСодержимое Excel:");

            for (Row row : sheet) {

                for (Cell cell : row) {

                    switch (cell.getCellType()) {

                        case STRING ->
                                System.out.print(
                                        cell.getStringCellValue()
                                                + "\t");

                        case NUMERIC ->
                                System.out.print(
                                        (int) cell.getNumericCellValue()
                                                + "\t");
                    }
                }

                System.out.println();
            }

            workbook.close();

        } catch (Exception e) {
            System.out.println(
                    "Ошибка чтения Excel файла");
        }
    }
}