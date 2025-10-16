package readExcel;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ReadExcel {
	public static void main(String[] args) throws IOException {

		// Step 1
		String path = "E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";

		// Step 2
		FileInputStream file = new FileInputStream(path);
		// Step 3
		XSSFWorkbook wb = new XSSFWorkbook(file);
		// Step 4 from work book get the sheet name where data is available
		XSSFSheet sheet = wb.getSheet("TestData");
		// Step 5
		XSSFRow row = sheet.getRow(0);
		// step 6 
		XSSFCell cell=row.getCell(0);
		//step 7
		String data=cell.getStringCellValue();
		System.out.println(cell);
	}

}
