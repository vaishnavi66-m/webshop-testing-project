package utils;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelData {

	String epath = "src\\test\\resources\\testdata\\DemoWebShop.xlsx";

	XSSFWorkbook wb;
	XSSFSheet sh;

	public void loadExcel(String shName) throws Exception {

		FileInputStream fin = new FileInputStream(epath);
		wb = new XSSFWorkbook(fin);
		sh = wb.getSheet(shName);

	}

	public int shCount() {
		return sh.getLastRowNum();
	}

	public String getStringValue(int row, int cell) {
		return sh.getRow(row).getCell(cell).getStringCellValue();
	}

	public String getNumericValue(int row, int cell) {

		int n = (int) sh.getRow(row).getCell(cell).getNumericCellValue();
		return n + "";

	}

	public void setStringValue(int r, int c, String val) throws Exception {

		Row row = sh.getRow(r);

		if (row == null) {
			row = sh.createRow(r);
		}

		Cell cell = row.getCell(c);

		if (cell == null) {
			cell = row.createCell(c);
		}

		cell.setCellValue(val);

		FileOutputStream fout = new FileOutputStream(epath);
		wb.write(fout);
		fout.close();

	}

}