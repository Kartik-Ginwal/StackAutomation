package com.mywizardaiops.utilitymthds;


import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFFormulaEvaluator;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcelBrowserCompatibility {

	public List<List<Object>> readExcel(String filePath, String fileName, String sheetName) {

		List<List<Object>> arrayExcelData = new ArrayList<List<Object>>();
		try {

			File file = new File(filePath + fileName);
			// System.out.println("filePath+fileName: " + filePath + fileName);
			FileInputStream inputStream = new FileInputStream(file);
			Workbook workbook = null;
			String fileExtensionName = fileName.substring(fileName.indexOf("."));

			if (fileExtensionName.equals(".xlsx")) {
				workbook = new XSSFWorkbook(inputStream);
			} else if (fileExtensionName.equals(".xlsm")) {
				workbook = new XSSFWorkbook(inputStream);
			} else if (fileExtensionName.equals(".xls")) {
				workbook = new HSSFWorkbook(inputStream);
			}
			// System.out.println(sheetName);
			Sheet sheet = workbook.getSheet(sheetName);
			int rowCount = sheet.getLastRowNum();
			int noOfRows = sheet.getPhysicalNumberOfRows();
			// System.out.println("PhysicalNumberOfRows = "+noOfRows);
			if (noOfRows == 0) {

				// System.out.println(sheetName + " does not have any action to perform through sikuli");
			} else if (noOfRows != 0) {

				XSSFFormulaEvaluator.evaluateAllFormulaCells(workbook);
				for (int i = 0; i <= rowCount; i++) {
					Row row = sheet.getRow(i);
					int colCount = sheet.getRow(i).getLastCellNum();
					Cell cell = row.getCell(0);
					List<Object> arrayExcelDatarow1 = new ArrayList<Object>();
					for (int j = 0; j < colCount; j++) {
						cell = row.getCell(j);
						CellType type = row.getCell(j).getCellType();
						if (type == CellType.STRING) {
							arrayExcelDatarow1.add(cell.getStringCellValue());
						} else if (type == CellType.NUMERIC) {
							arrayExcelDatarow1.add(cell.getNumericCellValue());
						} else if (type == CellType.FORMULA) {
							arrayExcelDatarow1.add(cell.getRichStringCellValue());
						}
					}
					arrayExcelData.add(arrayExcelDatarow1);
				}
				// System.out.println("Data " + arrayExcelData);
				// System.out.println(arrayExcelData.size());
				// System.out.println(arrayExcelData.get(0).size());

			}
		} catch (Exception e) {
			//e.printStackTrace();
		}
		return arrayExcelData;
	}

}
