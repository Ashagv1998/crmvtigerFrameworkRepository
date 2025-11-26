package advanceSeleniumPractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

import com.mysql.jdbc.Driver;

public class JdbcSampleTest {
	@Test
	public void jdbcConnector() throws SQLException
	{
		Driver driverRef=new Driver();
		DriverManager.registerDriver(driverRef);
		Connection con=DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/projects","root","root");
		System.out.println("done");
		Statement st=con.createStatement();
		ResultSet re=st.executeQuery("select * from project");
		re.next();
		
		/* to get single data from the table
		 * 
		 */
		String data=re.getString(1);
		String data1=re.getString(2);
		/*to get all the data from the table
		 * 
		 */
		while(re.next()) 
		{
			System.out.println(re.getString(1)+"/t"+re.getString(2+"/t"+re.getString(3)));
		}
		con.close();
		
	}

}
