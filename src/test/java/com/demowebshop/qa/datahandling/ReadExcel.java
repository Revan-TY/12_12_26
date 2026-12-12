package com.demowebshop.qa.datahandling;

import java.io.IOException;

import org.testng.annotations.DataProvider;

import com.demowebshop.qa.utilities.ExcelUtility;

public class ReadExcel {

	@DataProvider(name = "registerdata")
	public static String[][] getRegisterData() throws IOException {
		int lastRow = ExcelUtility.getLastRow("./src/test/resources/excelData/demowebshopdata.xlsx", "registerData");
		int lastCell = ExcelUtility.getLastCell("./src/test/resources/excelData/demowebshopdata.xlsx", "registerData",
				0);

		String[][] data = new String[lastRow + 1][lastCell];
		for (int r = 0; r <= lastRow; r++) {
			for (int c = 0; c < lastCell; c++) {

				data[r][c] = ExcelUtility.getData("./src/test/resources/excelData/demowebshopdata.xlsx", "registerData",
						r, c);

			}
		}

		return data;
	}
}
