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

public class ExcelKey extends BasicTest {

	public static FileInputStream fis;

	public static XSSFWorkbook wb;

	public static XSSFSheet ws;

	public static HashMap<String, String> filesExcel(String testcase) {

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

		ArrayList<Row> DataRow = getDataExcel(ws, testcase);

		HashMap<String, String> hMap = new HashMap<String, String>();

		for (int i = 0; i < DataRow.size(); i++) {
			int noOfcells = DataRow.get(i).getLastCellNum();

			for (int j = 1; j < noOfcells; j++) {
				hMap.put(DataRow.get(0).getCell(j).getStringCellValue(),
						       DataRow.get(1).getCell(j).getStringCellValue());
			}
		}

		return hMap;

	}

	private static ArrayList<Row> getDataExcel(XSSFSheet ws2, String testcase) {

		ArrayList<Row> ExcelRow = new ArrayList<Row>();

		for (int i = 0; i <= ws.getLastRowNum(); i++) {
			if (ws.getRow(i) != null) {
				ExcelRow.add(ws.getRow(i));
			}
		}

		ArrayList<Row> ExcelCases = new ArrayList<Row>();

		for (int i = 0; i < ExcelRow.size(); i++) {
			if (ExcelRow.get(i).getCell(0).getStringCellValue().equalsIgnoreCase(testcase)) {
				ExcelCases.add(ExcelRow.get(i));
			}
		}

		return ExcelCases;

	}

}
