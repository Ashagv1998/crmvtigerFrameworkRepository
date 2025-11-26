package com.dataBaseUtility;


import java.sql.Connection;
import java.sql.DriverManager;

import com.mysql.jdbc.Driver;

public class DatabaseUtility {
	Connection con;
	public void getDbConnection(String url,String username,String password) {
	try
	{
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		Connection con=DriverManager.getConnection(url, username, password);
	}
	catch(Exception e)
    {
		
    }
  }	


	
public void closeDbConnection() 
{
	try{
		 con.close();
	   }
	catch(Exception e) 
	{
		
	}

  }
}