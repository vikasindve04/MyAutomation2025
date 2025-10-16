package readExcel_MyPractice;

import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class readExcel {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String filePath=System.getProperty("user.dir")+"\\src\\readExcel_MyPractice\\TestData.xlsx";
				
		XSSFWorkbook wb=new XSSFWorkbook(filePath);
		XSSFSheet sheet=wb.getSheet("TestData");
		XSSFRow row=sheet.getRow(1);
		XSSFCell cell=row.getCell(1);
		//String 
		System.out.println(cell.getStringCellValue());
		
		}
}
