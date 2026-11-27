package demo.utils;

import org.testng.annotations.DataProvider;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class ExcelDataProvider {

    @DataProvider(name = "youtubeSearchData")
    public static Object[][] getSearchData() throws IOException {

        String filePath = System.getProperty("user.dir")
                + "/src/test/resources/data.xlsx";

        List<Object[]> records = new ArrayList<>();

        try (FileInputStream file = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(file)) {

            Sheet sheet = workbook.getSheetAt(0);
            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= sheet.getLastRowNum(); i++) {

                Row row = sheet.getRow(i);

                if (row == null) {
                    continue;
                }

                Cell cell = row.getCell(0);

                if (cell == null) {
                    continue;
                }

                String searchItem = formatter.formatCellValue(cell).trim();

                if (!searchItem.isEmpty()) {
                    records.add(new Object[]{searchItem});
                }
            }
        }

        return records.toArray(new Object[0][]);
    }
}
