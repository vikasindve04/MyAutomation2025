package readExcel;

import java.io.FileInputStream;
import java.io.IOException;

import javax.print.DocFlavor.STRING;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;

public class TestReadExcel {

	@Test
	public void test1() throws IOException {
		
			/*String path="E:\\MyAutomation2025\\MyAutomation2025\\TestNGProject_MyPractice\\src\\readExcel\\TestData.xlsx";
			FileInputStream file=new FileInputStream(path);
			
			XSSFWorkbook wb=new XSSFWorkbook(file);
			XSSFSheet sheet=wb.getSheet("TestData");
			XSSFRow row=sheet.getRow(0);
			XSSFCell cell=row.getCell(0);
			System.out.println(cell);*/
		ExcelFunctionLibrary2 fl=new ExcelFunctionLibrary2();
		String celldt=fl.getCellData("TestData", 0,0);
		System.out.println(celldt);
	
		int rowCount=fl.getRowCount("TestData");
		System.out.println(rowCount);
		
		int cellCount=fl.getCellCount("TestData");
		System.out.println(cellCount);
		}
		
		
	
}
