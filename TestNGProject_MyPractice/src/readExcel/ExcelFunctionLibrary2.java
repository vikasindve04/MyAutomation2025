package readExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelFunctionLibrary2 {

	//-------------beginning of get Excel Data-----------------------------------------------------
	
	public String getCellData(String sheetName, int rowNumber, int CellNumber) throws IOException {


		String path="E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";
		
		FileInputStream file=new FileInputStream(path);
		XSSFWorkbook wb=new XSSFWorkbook(path);
		XSSFSheet sheet=wb.getSheet(sheetName);
		XSSFRow row=sheet.getRow(rowNumber);
		XSSFCell cell=row.getCell(CellNumber);
		String data= cell.getStringCellValue();
		return data;
		
	}
	// sheet.getPhysicalNumberOfRows();// this will return number of rows in sheet
	 public int getRowCount(String sheetName) throws IOException {
		 String path="E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";
			
			FileInputStream file=new FileInputStream(path);
			XSSFWorkbook wb=new XSSFWorkbook(path);
			XSSFSheet sheet=wb.getSheet(sheetName);
			int row=sheet.getPhysicalNumberOfRows();
			return row;
	 }
	 public int getCellCount(String sheetName) throws IOException {
		 
		 String path="E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";
			
			FileInputStream file=new FileInputStream(path);
			XSSFWorkbook wb=new XSSFWorkbook(path);
			XSSFSheet sheet=wb.getSheet(sheetName);
			int cellCount=sheet.getRow(0).getPhysicalNumberOfCells();
			return cellCount;
	 }
	// sgetNumberOfColumns ;// this will return number of column in sheet
}
