package advanceSeleniumPractice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class VtigerautomationIntegration {

	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\commondata.properties");
		Properties p=new Properties();
		p.load(fis);
		String browser=p.getProperty("Browser");
		String URL=p.getProperty("url");
		String username=p.getProperty("UN");
		String password=p.getProperty("PWD");
		FileInputStream fs=new FileInputStream("C:\\Users\\user\\OneDrive\\Desktop\\selenium part3\\STUDENT.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("SDETAILS");
		Row r=sh.getRow(4);
		

	}

}

