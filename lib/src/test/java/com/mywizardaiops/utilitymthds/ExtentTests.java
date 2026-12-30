package com.mywizardaiops.utilitymthds;


import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtentTests {

	public static ExtentReports extent ;
	 public static String timestamp() 
	   {
	    return new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
	   }
	
	  public static synchronized ExtentReports ExtentReporter(ITestContext context, String className) {
		  try {
			String time=timestamp();
		
		  if (extent == null) {
			  extent = new ExtentReports();
			  ExtentSparkReporter spark;
			  String suiteFileName = context.getCurrentXmlTest().getName();
			  if(suiteFileName.contains("Shakeout")) {
				  spark = new ExtentSparkReporter("Report/Spark/ShakeoutStackTests.html");
			  }
			  else {
				  spark = new ExtentSparkReporter("Report/Spark/StackTests.html");
			  }
		      extent.attachReporter(spark);
			   
		  }
		 
		  } catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		  return extent;
	  }
		  
	
	  public static synchronized void flushExtentReports() {
			extent.flush();
	  }
	 
	 
	 

}
