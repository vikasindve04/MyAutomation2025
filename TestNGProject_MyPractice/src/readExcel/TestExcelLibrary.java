package readExcel;

import java.io.IOException;

public class TestExcelLibrary {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		ExcelFunctionLibrary ef = new ExcelFunctionLibrary();
		
		
//		String data1 = ef.getCellData("TestData", 1, 1);
//		System.out.println(data1);
//		String data2 = ef.getCellData("TestData2", 0, 0);
//		System.out.println(data2);
		
		//in below code row and column numbers are hard coded.
		
		  /* for (int r=0;r<=3;r++) {
			for(int c=0;c<=1;c++) {
				System.out.println(ef.getCellData("TestData", r, c));
			 }
		   }*/
		
		//in below code we can provide values of row and column.
		int rowCount=ef.getNumberOfRows("TestData");
		int columnCount=ef.getNumberOfColumns("TestData", 1);
		
//		for (int r=0;r<=rowCount-1;r++) {
//			for(int c=0;c<=1;c++) {
//				System.out.println(ef.getCellData("TestData", r, c));
//			 }
//		   }
		
		/*int rowCount=ef.getNumberOfRows("TestData");
		
		System.out.println(rowCount);
		System.out.println(ef.getNumberOfColumns("TestData", 0));*/
		ef.setCellData("WriteData",0,1,"Hridansh");
		
	}

}
