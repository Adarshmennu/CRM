package genaricFileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {

	
	public String getDataFromExcelFile(String sheet, int rowNum, int cellNum) throws IOException {
		
		FileInputStream fis=new FileInputStream("./TestscriptData/sele.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data = wb.getSheet(sheet).getRow(rowNum).getCell(cellNum).toString();
		return data;
	}
	
	public int getRowCount(String sheet) throws IOException {
	
		FileInputStream fis=new FileInputStream("./TestscriptData.sele.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheet).getLastRowNum() ;
		return rowCount;
	}
	
	public void setDataIntoExcel(String sheet, int row, int cell, String data) throws IOException {
		FileInputStream fis=new FileInputStream("./TestscriptData.sele.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		wb.getSheet(sheet).getRow(row).getCell(cell).toString();
 		FileOutputStream fos=new FileOutputStream("./TestscriptData.sele.xlsx");
		wb.write(fos);
		wb.close();
		
	}
}
