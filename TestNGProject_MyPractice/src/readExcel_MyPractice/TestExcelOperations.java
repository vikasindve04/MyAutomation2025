package readExcel_MyPractice;

import java.io.IOException;

public class TestExcelOperations {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		// Get Cell data( get Coloumn value)
		ExcelFunctionLibrary_MyPractice exLib = new ExcelFunctionLibrary_MyPractice();
		String CellData = exLib.getCellData("TestData", 2, 1);
		System.out.println(CellData);
		
		
		// Get Row Count--
		int rowCount=exLib.getRowCount("TestData");
		System.out.println(rowCount);
		
		// Get Cell/Column count--
		int clmCount=exLib.getColumnCount("TestData", 1);
		System.out.println(clmCount);
		System.out.println("*********************************************************");
		
		/*for (int r=0;r<rowCount;r++) {
			for (int c=0;c<clmCount;c++) {
				System.out.print(exLib.getCellData("TestData", r, c)+" ");
			}
			System.out.println();
			
		}*/
		 
		exLib.setCellData("WriteData", 0, 1, "Reyaansh");
	}

}
