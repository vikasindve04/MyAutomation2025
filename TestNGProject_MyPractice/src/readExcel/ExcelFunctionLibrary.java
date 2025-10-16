package readExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFunctionLibrary {

	//-------------beginning of get Excel Data-----------------------------------------------------
	public String getCellData(String sheetName, int rowNumber, int columnNumber) throws IOException {
		// Step 1
		String path="E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";
		// Step 2
		FileInputStream file = new FileInputStream(path);
		// Step 3
		XSSFWorkbook wb = new XSSFWorkbook(file);
		// Step 4 from work book get the sheet name where data is available
		XSSFSheet sheet = wb.getSheet(sheetName);

		// Step 5
		XSSFRow row = sheet.getRow(rowNumber);

		// step 6
		XSSFCell cell = row.getCell(columnNumber);
		// Step 7
		String data = cell.getStringCellValue();
		// System.out.println(cell);
		return data;
	}

	// sheet.getPhysicalNumberOfRows();// this will return number of rows in sheet
	public int getNumberOfRows(String sheetName) throws IOException {
		// Step 1
		String path="E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";
		// Step 2
		FileInputStream file = new FileInputStream(path);
		// Step 3
		XSSFWorkbook wb = new XSSFWorkbook(file);
		// Step 4 from work book get the sheet name where data is available
		XSSFSheet sheet = wb.getSheet(sheetName);
		return sheet.getPhysicalNumberOfRows();
	}

	public int getNumberOfColumns(String sheetName, int rowNumber) throws IOException {
		// Step 1
		String path="E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";
		// Step 2
		FileInputStream file = new FileInputStream(path);
		// Step 3
		XSSFWorkbook wb = new XSSFWorkbook(file);
		// Step 4 from work book get the sheet name where data is available
		XSSFSheet sheet = wb.getSheet(sheetName);
		// Step 5
		return sheet.getRow(rowNumber).getPhysicalNumberOfCells();

		// return columnCount;
	}
	//-------------End  of get Excel Data-----------------------------------------------------
	
	//-------------beginning of Write Excel Data-----------------------------------------------------
	public void  setCellData(String sheetName, int rowNumber, int columnNumber ,String value) throws IOException {
		// Step 1
		String path="E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";
		// Step 2
		FileInputStream file = new FileInputStream(path);
		// Step 3
		XSSFWorkbook wb = new XSSFWorkbook(file);
		// Step 4 from work book get the sheet name where data is available
		XSSFSheet sheet = wb.getSheet(sheetName);
		// Step 5
		XSSFRow row = sheet.getRow(rowNumber);
		if (row == null) {
	        row = sheet.createRow(rowNumber);
	    }
			// step 6
		XSSFCell cell = row.getCell(columnNumber);
		// Step 7
		if (cell == null) {
	        cell = row.createCell(columnNumber);
	    }
		cell.setCellValue(value);
		// Step 8
		FileOutputStream fileOut=new FileOutputStream(path);
		wb.write(fileOut);
		 
	}
}

