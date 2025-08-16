package Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import BaseTest.BasicTest;

public class CucumberKey extends BasicTest {

	public static FileInputStream fis;

	public static XSSFWorkbook wb;

	public static XSSFSheet ws;

	public static HashMap<String, String> restarunt(String testcase) {

		try {
			fis = new FileInputStream("D:\\New folder\\Cucumber\\ExcelFolder\\CucumberFile\\CucumberBdd.excel.xlsx");
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		try {
			wb = new XSSFWorkbook(fis);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		ws = wb.getSheet("Sheet1");

		ArrayList<Row> datarow = getdataExcel(ws, testcase);

		HashMap<String, String> hMap = new HashMap<String, String>();

		for (int i = 0; i < datarow.size(); i++) {
			int noOfCells = datarow.get(i).getLastCellNum();

			for (int j = 1; j < noOfCells; j++) {
				hMap.put(datarow.get(0).getCell(j).getStringCellValue(),
						       datarow.get(1).getCell(j).getStringCellValue());
			}
		}

		return hMap;

	}

	private static ArrayList<Row> getdataExcel(XSSFSheet ws2, String testcase) {

		ArrayList<Row> excelRow = new ArrayList<Row>();

		for (int i = 0; i <= ws.getLastRowNum(); i++) {
			if (ws.getRow(i) != null) {
				excelRow.add(ws.getRow(i));
			}
		}

		ArrayList<Row> excelcolumn = new ArrayList<Row>();

		for (int i = 0; i < excelRow.size(); i++) {
			if (excelRow.get(i).getCell(0).getStringCellValue().equalsIgnoreCase(testcase)) {
				excelcolumn.add(excelRow.get(i));
			}
		}

		return excelcolumn;

	}

}
