package com.aaa.demo;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.util.Date;

/**
 * 作者:[LYW]
 */
public class Output {

    public static void main(String[] args) throws Exception {

        //POI中使用Workbook对Excel对象进行建模.

        // 定义一个工作簿
        Workbook wb = new HSSFWorkbook();
        //创建Sheet页 默认名为sheet+编号编号从0开始
        Sheet sheet = wb.createSheet();
        //创建行
        Row row = sheet.createRow(0);
        //创建单元格
        Cell cell = row.createCell(0);
        //给单元格 设置值
        cell.setCellValue(1);			//int行

        row.createCell(1).setCellValue(1.2);	//float
        row.createCell(2).setCellValue("这是一个字符串");	//String
        row.createCell(3).setCellValue(new Date());		//Date类型
        row.createCell(4).setCellValue(false);		//Boolean类型

        row = sheet.createRow(4);
        for(int i=0; i<20; i++) {
            row.createCell(i).setCellValue("谢清照啊");
        }

        //定义输出流
        OutputStream out = new FileOutputStream("E://HelloWorld.xls");
        System.out.println("执行完毕");
        wb.write(out);
        out.close();
    }
}
