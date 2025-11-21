package UtilityLayer;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import BaseLayer.BaseClass;

public class ExcelReader extends BaseClass{

	
	static XSSFSheet sheet;

	public ExcelReader(String ExPath,String Sheetname) throws IOException
	{
		FileInputStream fis = new FileInputStream(ExPath);
		
		XSSFWorkbook book = new XSSFWorkbook(fis);
		
		 sheet=book.getSheet(Sheetname);
	}
	
	public static Object checkCellType(int row,int cell) 
	{
		XSSFCell cells=sheet.getRow(row).getCell(cell);
		
		 if(cells == null || cells.getCellType()==cells.CELL_TYPE_BLANK)
		 {
			 return " ";
		 }
		 else
		 {
			 if(cells.getCellType()==cells.CELL_TYPE_STRING)
			 {
				 return cells.getStringCellValue();
			 }
			 else if(cells.getCellType()==cells.CELL_TYPE_BOOLEAN)
			 {
				 return cells.getBooleanCellValue();
			 }
			 else if(cells.getCellType()==cells.CELL_TYPE_NUMERIC)
			 {
				 return cells.getRawValue();
			 }
			 else
			 {
				 System.out.println("Please enter valid cell type");
			 }
			 return cells;
		 }
	}
	
	
	public static List<Map<String,Object>> getTestData()
	{
		int rowcount=sheet.getLastRowNum()+1;
		int cellcount=sheet.getRow(0).getLastCellNum();
		
		List<Map<String,Object>> rowTestData = new ArrayList<Map<String,Object>>();
		
		for(int i=1;i<rowcount;i++)
		{
			Map<String,Object> columnTestData= new LinkedHashMap<String,Object>();
			
			for(int j=0;j<cellcount;j++)
			{
				String columnName=checkCellType(0, j).toString();
				Object columnValue=checkCellType(i, j);
				
				columnTestData.put(columnName, columnValue);
			}
			rowTestData.add(columnTestData);
		}
		return rowTestData;
	}
}
