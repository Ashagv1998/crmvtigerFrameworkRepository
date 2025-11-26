package com.FileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
public String getDataFromExcel(String sheetName,int rowNum,int cellNum) throws EncryptedDocumentException, IOException 
 {
	FileInputStream fis=new FileInputStream("./TestData/Vtiger.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	String data=wb.getSheet(sheetName).getRow(rowNum).getCell(cellNum).toString();
	wb.close();
	return data;
	
 }
public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException 
 {
	FileInputStream fis=new FileInputStream("./TestData/Vtiger.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	int rowCount=wb.getSheet(sheetName).getLastRowNum();	
	return rowCount;
	
 }
public void setDataIntoExcelString(String sheetName,int rowNum,int cellNum,String data) throws EncryptedDocumentException, IOException 
{
	FileInputStream fis=new FileInputStream("./TestData/Vtiger.xlsx");
	Workbook wb=WorkbookFactory.create(fis);
	wb.getSheet(sheetName).getRow(rowNum).createCell(cellNum);
	FileOutputStream fos=new FileOutputStream("./TestData/Vtiger.xlsx");
	wb.write(fos);
	wb.close();
}
public List<String>getMultipleDataFromExcelFile(String sheetName,int startRowIndex,int startCellIndex) throws EncryptedDocumentException, IOException
{
	FileInputStream fis=new FileInputStream(IPathUtility.excelpath);
	Workbook wb=WorkbookFactory.create(fis);
	Sheet sh=wb.getSheet(sheetName);
	DataFormatter df=new DataFormatter();
	List<String>a1=new ArrayList<String>();
	for(int i=startRowIndex;i<=sh.getLastRowNum();i++) 
	{
		try 
		{
			Row r=sh.getRow(i);
			for(int j=startCellIndex;j<r.getLastCellNum();j++) 
			{
				Cell c=r.getCell(j);
				String value=df.formatCellValue(c);
				a1.add(value);
			}
		}
		catch(NullPointerException e) 
		{
			
		}
	}
	return a1;
  }
}
