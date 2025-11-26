package com.JavaUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	/* to generate a random number
	 * 
	 */
	public int getRandomNumber(int bound) 
	{
		Random random=new Random();
		int randomnumber=random.nextInt(bound);
		return randomnumber;
	}
	/** This is a generic method to fetch calendar details for the given pattern
	 * 
	 * @param pattern
	 * @return
	 */
	public String getSystemDate() 
	{
		Calendar cal=Calendar.getInstance();
		Date d=cal.getTime();
		SimpleDateFormat sdf=new SimpleDateFormat("YYYY-MM-dd");
		String date=sdf.format(d);
		return date;
	}
	public String getRequiredDate(int days) 
	{
		Calendar cal=Calendar.getInstance();
		SimpleDateFormat sdf=new SimpleDateFormat("YYYY-MM-dd");
		cal.add(Calendar.DAY_OF_MONTH,days);
		String reqDate=sdf.format(cal.getTime());
		return reqDate;
	}
}
