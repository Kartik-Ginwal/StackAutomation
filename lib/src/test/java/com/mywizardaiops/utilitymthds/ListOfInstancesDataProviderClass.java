package com.mywizardaiops.utilitymthds;

import org.testng.annotations.Test;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class ListOfInstancesDataProviderClass {

	public static int count =0;
	
	@DataProvider(parallel=false)
    public static Object[][] dataMethod() {
		String[][] arrayExcelData = null ;
    	try{
    		 String filePath = System.getProperty("user.dir")+"/InputData/";
    		 String fileName = "InputSheet.xlsx";
    		 String sheetName = "ListofInstances";
    		 
    		 File file =    new File(filePath+fileName);
    		 
//    		 // System.out.println(filePath+fileName);
    		 FileInputStream inputStream = new FileInputStream(file);
    		 Workbook workbook = null;
    		 String fileExtensionName = fileName.substring(fileName.indexOf("."));
    		 if(fileExtensionName.equals(".xlsx")){
    			 workbook = new XSSFWorkbook(inputStream);
    		 }
    		 else if(fileExtensionName.equals(".xls")){
    			 workbook = new HSSFWorkbook(inputStream);
    		 }

    		 Sheet sheet = workbook.getSheet(sheetName);
    		 int rowCount = sheet.getLastRowNum()/*-sheet.getFirstRowNum()*/;
    		 int colCount = sheet.getRow(0).getLastCellNum();
    		 //Defined the dimensions of array
    		 arrayExcelData = new String[rowCount][colCount];
    		 
    		 
    		 for (int i = 1; i <=rowCount;i++) {
    			 Row row = sheet.getRow(i);
    			 int colcount=row.getLastCellNum();
        			 for (int j = 0; j < colcount; j++) {
        				 arrayExcelData[i-1][j]=row.getCell(j).getStringCellValue();
        			 }
    		 }
    	} catch (Exception e) {
    		e.printStackTrace();
    	}
		return arrayExcelData;
    } 
	@Test
	@DataProvider(parallel=false)
    public static Object[][] test(Method m) {
		String[][] arrayExcelData = null ;
		 String sheetName = "";
    	try{
    		 String filePath = System.getProperty("user.dir")+"/InputData/";
    		 String fileName = "InputSheet.xlsx";
    		 if(m.getName().equalsIgnoreCase("TestDefaultAggregationRuleset")||m.getName().equalsIgnoreCase("verifyNewRulesetAggregationWebElements")) {
    			 sheetName = "Aggregation";
    		 }else {
    			 sheetName = "ListofInstances";
    		 }
    		 
    		 File file =    new File(filePath+fileName);
    		 
//    		 // System.out.println(filePath+fileName);
    		 FileInputStream inputStream = new FileInputStream(file);
    		 Workbook workbook = null;
    		 String fileExtensionName = fileName.substring(fileName.indexOf("."));
    		 if(fileExtensionName.equals(".xlsx")){
    			 workbook = new XSSFWorkbook(inputStream);
    		 }
    		 else if(fileExtensionName.equals(".xls")){
    			 workbook = new HSSFWorkbook(inputStream);
    		 }

    		 Sheet sheet = workbook.getSheet(sheetName);
    		 int startrowcount =1;
    		 int rowCount = sheet.getLastRowNum();
    		 int colCount = sheet.getRow(0).getLastCellNum();
    		 //Defined the dimensions of array
    		 if(m.getName().equalsIgnoreCase("TestDefaultAggregationRuleset")) {
    			 startrowcount=1;
    			 rowCount =64;
    		 }else if(m.getName().equalsIgnoreCase("verifyNewRulesetAggregationWebElements")) {
    			 startrowcount=65;
    			 rowCount = sheet.getLastRowNum();
    		 }

    		 arrayExcelData = new String[rowCount][colCount];
    		 for (int i = startrowcount; i <=rowCount;i++) {
    			 Row row = sheet.getRow(i);
//    			 // System.out.println("i "+i);
    			 int colcount=row.getLastCellNum();
//    				 // System.out.println("No of cols "+row.getLastCellNum());
        			 for (int j = 0; j < colcount; j++) {
   //     				  System.out.println(row.getCell(j).getStringCellValue());
        				 arrayExcelData[i-1][j]=row.getCell(j).getStringCellValue();
        			 }
    		 }
    	} catch (Exception e) {
    		//e.printStackTrace();
    	}
		return arrayExcelData;
    } 
	
	@DataProvider()
    public static Object[][] modelConfigData() {
		String[][] arrayExcelData = null ;
    	try{
    		 String filePath = System.getProperty("user.dir")+"/InputData/";
    		 String fileName = "InputSheet.xlsx";
    		 String sheetName = "Model Settings";
    		 
    		 File file =    new File(filePath+fileName);
//    		 // System.out.println(filePath+fileName);
    		 FileInputStream inputStream = new FileInputStream(file);
    		 Workbook workbook = null;
    		 String fileExtensionName = fileName.substring(fileName.indexOf("."));
    		 if(fileExtensionName.equals(".xlsx")){
    			 workbook = new XSSFWorkbook(inputStream);
    		 }
    		 else if(fileExtensionName.equals(".xls")){
    			 workbook = new HSSFWorkbook(inputStream);
    		 }

    		 Sheet sheet = workbook.getSheet(sheetName);
//    		 // System.out.println("No of rows " + sheet.getLastRowNum()+"||");
    		 int rowCount = sheet.getLastRowNum()/*-sheet.getFirstRowNum()*/;
    		 int colCount = sheet.getRow(0).getLastCellNum();
    		 //Defined the dimensions of array
    		 arrayExcelData = new String[rowCount][colCount];
    		 
    		 
    		 for (int i = 1; i <=rowCount;i++) {
    			 Row row = sheet.getRow(i);
//    			 // System.out.println("i "+i);
    			 int colcount=row.getLastCellNum();
//    				 // System.out.println("No of cols "+row.getLastCellNum());
        			 for (int j = 0; j < colcount; j++) {
//        				 // System.out.println(row.getCell(j).getStringCellValue());
        				 arrayExcelData[i-1][j]=row.getCell(j).getStringCellValue();
        			 }
    		 }
    	} catch (Exception e) {
    		//e.printStackTrace();
    	}
		return arrayExcelData;
    } 
	
	public ArrayList<String> datafromExcel(String sheetName,int rowstart,int rowend, int colstart, int colend) {
		ArrayList<String> arrayExcelData = new ArrayList() ;
    	try{
    		 String filePath = System.getProperty("user.dir")+"/InputData/";
    		 String fileName = "InputSheet.xlsx";
    		 //String sheetName = "ListOfInstances";
    		 
    		 File file =    new File(filePath+fileName);
//    		 // System.out.println(filePath+fileName);
    		 FileInputStream inputStream = new FileInputStream(file);
    		 Workbook workbook = null;
    		 String fileExtensionName = fileName.substring(fileName.indexOf("."));
    		 if(fileExtensionName.equals(".xlsx")){
    			 workbook = new XSSFWorkbook(inputStream);
    		 }
    		 else if(fileExtensionName.equals(".xls")){
    			 workbook = new HSSFWorkbook(inputStream);
    		 }

    		 Sheet sheet = workbook.getSheet(sheetName);
//    		 // System.out.println("No of rows " + sheet.getLastRowNum()+"||");
    		 int rowCount = sheet.getLastRowNum()/*-sheet.getFirstRowNum()*/;
    		 int colCount = sheet.getRow(0).getLastCellNum();
    		 //Defined the dimensions of array
    		// arrayExcelData = new String[rowCount][colCount];
    		 
    		 for (int i = rowstart-1; i <=rowend-1;i++) {
    			 Row row = sheet.getRow(i);
//    			 // System.out.println("i "+i);
    			 int colcount=row.getLastCellNum();
				 System.out.println("No of cols "+colend);
        			 for (int j = colstart-1; j <= colend-1; j++) {
        				 if (row.getCell(j).getCellType().toString() == "STRING") {
            				 arrayExcelData.add(row.getCell(j).getStringCellValue());
               				 System.out.println(row.getCell(j).getStringCellValue());

        		         }
        		         else if (row.getCell(j).getCellType().toString() == "NUMERIC") {
            				 arrayExcelData.add(String.valueOf((row.getCell(j).getNumericCellValue())));
               				 System.out.println(String.valueOf((row.getCell(j).getNumericCellValue())));

        		         }else {
        		        	 arrayExcelData.add(row.getCell(j).getStringCellValue());
        		         }
//        				 // System.out.println("j "+j);
       				// System.out.println(row.getCell(j).getStringCellValue());
        			//	 arrayExcelData.add(row.getCell(j).getStringCellValue());

        			 }
    		 }
    	} catch (Exception e) {
    		e.printStackTrace();
    	}
		return arrayExcelData;
    } 
	
	@DataProvider
	public ArrayList<String> readJsonEditorTestData() {
		ArrayList<String> arrayExcelData = new ArrayList<String>() ;
    	try{
    		 String filePath = System.getProperty("user.dir")+"/InputData/";
    		 String fileName = "InputSheet.xlsx";
    		 String sheetName = "SW2.2";
    		 
    		 File file =    new File(filePath+fileName);
    		 FileInputStream inputStream = new FileInputStream(file);
    		 Workbook workbook = null;
    		 String fileExtensionName = fileName.substring(fileName.indexOf("."));
    		 if(fileExtensionName.equals(".xlsx")){
    			 workbook = new XSSFWorkbook(inputStream);
    		 }
    		 else if(fileExtensionName.equals(".xls")){
    			 workbook = new HSSFWorkbook(inputStream);
    		 }

    		 Sheet sheet = workbook.getSheet(sheetName);
    		 int rowCount = sheet.getLastRowNum()/*-sheet.getFirstRowNum()*/;
    		 int colCount = sheet.getRow(0).getLastCellNum();
    		 //Defined the dimensions of array
    		 //arrayExcelData = new String[rowCount][colCount];
    		 
    		 
//    		 for (int i = 1; i <=rowCount;i++) {
//    			 Row row = sheet.getRow(i);
//    			 // System.out.println("i "+i);
//    			 int colcount=row.getLastCellNum();
//    				 // System.out.println("No of cols "+row.getLastCellNum());
//        			 for (int j = 0; j < colcount; j++) {
//        				 // System.out.println(row.getCell(j).getStringCellValue());
//        				 arrayExcelData[i-1][j]=row.getCell(j).getStringCellValue();
//        			 }
//    		 }

			 int rowcount = sheet.getLastRowNum();
			 Row row = sheet.getRow(0);
    		 int colcount = row.getLastCellNum();
    		 for(int i=0;i<colCount; i++) {
    			 String colheader = row.getCell(i).getStringCellValue();
    			 if(colheader.equalsIgnoreCase("")) {
    				 
    			 }
    		 }
    		 
    		 
    	} catch (Exception e) {
    		//e.printStackTrace();
    	}
		return arrayExcelData;
    
	}
}
