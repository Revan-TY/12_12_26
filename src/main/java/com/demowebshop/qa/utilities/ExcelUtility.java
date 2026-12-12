package com.demowebshop.qa.utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {

	static FileInputStream fis;
	static XSSFWorkbook book;
	static XSSFSheet sheet;
	static XSSFRow Row;
	static XSSFCell Cell;

	public static String getData(String excelpath, String sheetName, int row, int cell) throws IOException {

		fis = new FileInputStream(excelpath);
		book = new XSSFWorkbook(fis);
		sheet = book.getSheet(sheetName);
		Row = sheet.getRow(row);
		XSSFCell Cell = Row.getCell(cell);
		return Cell.getStringCellValue();

	}

	public static int getLastRow(String excelpath, String sheetName) throws IOException {
		fis = new FileInputStream(excelpath);
		book = new XSSFWorkbook(fis);
		sheet = book.getSheet(sheetName);
		return sheet.getLastRowNum();
	}

	public static int getLastCell(String excelpath, String sheetName, int row) throws IOException {
		fis = new FileInputStream(excelpath);
		book = new XSSFWorkbook(fis);
		sheet = book.getSheet(sheetName);
		return sheet.getRow(row).getLastCellNum();
	}

}
