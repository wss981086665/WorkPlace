package com.aaa.demo;

import org.apache.poi.ss.usermodel.*;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Iterator;

public class Output2 {

    public static void main(String[] args) throws Exception {
        //创建输入流
        InputStream input = null;
        try {
            input = new FileInputStream("E://HelloWorld.xls");
            // 定义一个工作簿
            Workbook wb = WorkbookFactory.create(input);
            //创建Sheet页 默认名为sheet+编号编号从0开始
            Sheet sheet = wb.getSheetAt(0);
            //创建迭代器
            Iterator<Row> rowIterator = sheet.rowIterator();
            while (rowIterator.hasNext()) {
                Row r = rowIterator.next();
                if (r == null) {
                    System.out.println("Empty Row");
                    continue;
                }
                for (int i = r.getFirstCellNum(); i < r.getLastCellNum(); i++) {
                    Cell cell = r.getCell(i);
                    String cellValue = "";
                    switch (cell.getCellType()) {
                        case Cell.CELL_TYPE_STRING:
                            cellValue = cell.getRichStringCellValue().getString();
                            break;
                        case Cell.CELL_TYPE_NUMERIC:
                            if (DateUtil.isCellDateFormatted(cell)) {
                                cellValue = cell.getDateCellValue().toString();
                            } else {
                                cellValue = String.valueOf(cell.getNumericCellValue());
                            }
                            break;
                        case Cell.CELL_TYPE_BOOLEAN:
                            cellValue = String.valueOf(cell.getBooleanCellValue());
                            break;
                        case Cell.CELL_TYPE_FORMULA:
                            cellValue = String.valueOf(cell.getCellFormula());
                            break;
                        case Cell.CELL_TYPE_BLANK:
                            break;
                        default:
                    }
                    System.out.println("CellNum:" + i + " => CellValue:" + cellValue);
                }
            }
        } finally {
            if (input != null) {
                input.close();
            }
        }
    }
}
