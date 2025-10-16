package readExcel_MyPractice;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFunctionLibrary_MyPractice {

	String filePath = System.getProperty("user.dir") + "\\src\\readExcel_MyPractice\\TestData.xlsx";

	// Below function is used for get Cell Data
	public String getCellData(String sheetName, int rowNumber, int columnNumber) throws IOException {
		XSSFWorkbook wb = new XSSFWorkbook(filePath);
		XSSFSheet sheet =wb.getSheet(sheetName);
		XSSFRow row = sheet.getRow(rowNumber);
		XSSFCell column = row.getCell(columnNumber);
		String data = column.getStringCellValue();
		return data;
	}

	public void setCellData(String sheetName, int rowNumber, int columnNumber, String cellvalue) throws IOException {
		XSSFWorkbook wb = new XSSFWorkbook(filePath);
		XSSFSheet sheet = wb.getSheet(sheetName);
		XSSFRow row = sheet.getRow(rowNumber);
		if (row == null) {
			row = sheet.createRow(rowNumber);
		}
		XSSFCell column = row.getCell(columnNumber);

		if (column == null) {
			column = row.createCell(columnNumber);
		}
		// String data = column.getStringCellValue();
		column.setCellValue(cellvalue);
		FileOutputStream fileOut = new FileOutputStream(filePath);
		wb.write(fileOut);
		fileOut.flush();
		fileOut.close();
	}

	// Below function is used to get row count/number of rows
	public int getRowCount(String sheetname) throws IOException {
		XSSFWorkbook wb = new XSSFWorkbook(filePath);
		XSSFSheet sheetName = wb.getSheet(sheetname);
		int rowCount = sheetName.getPhysicalNumberOfRows();
		return rowCount;

	}

	public int getColumnCount(String sheetName, int row) throws IOException {
		XSSFWorkbook wb = new XSSFWorkbook(filePath);
		XSSFSheet sheetnm = wb.getSheet(sheetName);
		return sheetnm.getRow(1).getPhysicalNumberOfCells();

	}

}
