package com.mywizardaiops.stack.test;

import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Factory;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.mywizardaiops.stack.pageFactory.SplunkHomePageFactory;
import com.mywizardaiops.stack.pageFactory.StackCommonMethods_pagefactory;
import com.mywizardaiops.utilitymthds.CSVFileWriter;
import com.mywizardaiops.utilitymthds.ExtentTests;
import com.mywizardaiops.utilitymthds.General_methods;
import com.mywizardaiops.utilitymthds.ListOfInstancesDataProviderClass;
import com.mywizardaiops.utilitymthds.initialSetup;

public class Infra360HostMultipleInvestigation {
	
	WebDriver driver;
	CSVFileWriter CSVWriter;
	ExtentReports extent ;
	ExtentTest test1;
	WebDriverWait wait;
	Object[][] objCSVWebDriver = null;
	StackCommonMethods_pagefactory stackpf;
	SplunkHomePageFactory splunk;
	General_methods GeneralFunctions;
	initialSetup objSetup ;
	private String SplunkVersion;
	private String AppVersion;
	private String ApplicationName;
	private String ReleaseMonth;
	private String Region;
	private String DeploymentType;
	private String URL;
	private String AdminUsername;
	private String Password;
	private String UserUsername;
	private String UserPassword;
	private String browserName;
	private String className;



	ListOfInstancesDataProviderClass data = new ListOfInstancesDataProviderClass();
	ArrayList<String> testdata = new ArrayList<String>();

	@Factory(dataProviderClass = ListOfInstancesDataProviderClass.class, dataProvider = "dataMethod") 
	public Infra360HostMultipleInvestigation(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

		this.SplunkVersion = SplunkVersion;
		this.AppVersion = AppVersion;
		this.ApplicationName = ApplicationName;
		this.ReleaseMonth = ReleaseMonth;
		this.ReleaseMonth = ReleaseMonth;
		this.DeploymentType = DeploymentType;
		this.URL = URL;
		this.AdminUsername = AdminUsername;
		this.Password = GeneralFunctions.getPassword();
		this.UserUsername = UserUsername;
		this.UserPassword = UserPassword;
		this.className = this.getClass().getSimpleName();
	}


	@Parameters({"browserName"})
	@BeforeClass(alwaysRun = true)  
	public void launchURL(@Optional("Chrome")String browserName,ITestContext context) throws Throwable {
		extent = ExtentTests.ExtentReporter(context,className) ;
		 test1 = extent.createTest("Test "+this.getClass().getSimpleName());
		  ExtentTest test = test1.createNode("LoginMethod"+className);
		this.browserName = browserName;
		//extent = ExtentTests.ExtentReporter(context,className) ;
		//this.browserName = browserName;
		objSetup = new initialSetup(context,className) ;
		objCSVWebDriver = objSetup.setupNew(test,browserName, AppVersion, ApplicationName, ReleaseMonth,DeploymentType, URL, AdminUsername,  Password,this.getClass().getSimpleName(), browserName, context);  

		driver = (WebDriver) objCSVWebDriver[0][0];
		CSVWriter = (CSVFileWriter) objCSVWebDriver[0][1];
		//Navigating to Topology Page
		stackpf = new StackCommonMethods_pagefactory(driver,CSVWriter);
		splunk=new SplunkHomePageFactory(driver, CSVWriter);
		splunk.clickApp(test, browserName,className, DeploymentType, "GenWizard Stack Monitoring Suite", "Stack Homepage  | GenWizard");

	}


	@Test(priority = 0)
	public void NavigatetoDashboard  () {
		String TestScript = "Validate  Navigating to Dashboard";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript,"INFRA", "INFRA360 HOST",  "INFRA360 HOST Multiple Investigation");

	}
	
	
	@Test(priority = 1  )
	public void SelectHostMetricsToDisplay() {
		String TestScript = "Select Metrics and Host Name from Filter section";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement fieldXpath = driver.findElement(By.xpath("//div[contains(@id,'fieldset')]//label[text()='Host']//..//input"));
		
		
		stackpf.CheckHostMetricsToDisplay(test, browserName, className, testMethodName, TestScript, "Processor Metrics");
		stackpf.SelectValuesfromDropdown(test, browserName, className, testMethodName, TestScript,fieldXpath ,"Host","SYSACNWINDOWS04_BLACKOUT_MONTHLY", false);
		

	}
	

	
	@Test(priority = 2  )
	public void ValidateLineGraphforSelectedHostAndProcessMetrics() {
		String TestScript = "Validate Line graph Panels for Selected Process Metrics";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "Processor : % Processor Time");
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "Processor : CPU 15 Min Average");
		
		
	}
	

	@Test(priority = 3  )
	public void SelectMetricsToDisplay() {
		String TestScript = "Select Metrics and multi host from Filter section";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement fieldXpath = driver.findElement(By.xpath("//div[contains(@id,'fieldset')]//label[text()='Host']//..//input"));
		
		
		stackpf.CheckHostMetricsToDisplay(test, browserName, className, testMethodName, TestScript, "Network Metrics");
		stackpf.SelectValuesfromDropdown(test, browserName, className, testMethodName, TestScript,fieldXpath ,"Host","SYSACNLINUX02", true);
		stackpf.SelectValuesfromDropdown(test, browserName, className, testMethodName, TestScript,fieldXpath ,"Host","SYSACNLINUX04_BLACKOUT_MONTHLY", false);
		
		

	}
	
	
	@Test(priority = 4 )
	public void ValidateLineGraphforSelectedMultiHost() {
		String TestScript = "Validate Line graph Panels for Selected Process Metrics";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "TCPv4 : Connection Failures");
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "TCPv4 : Connections Reset");
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "TCPv4 : Connections Active");
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "IPv4 : Datagrams Received Address Errors");
	}
	
	
	@Test(priority = 5)
	public void ValidateCopyRight() throws InterruptedException {
		String TestScript = "Validate copyright";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.ValidateCopyRight(test, browserName, className, testMethodName, TestScript,"2001-2026 Accenture. All Rights Reserved. Powered By Accenture.");

	}
	
	
	@AfterMethod
	public void flushExtentTests() {
		ExtentTests.flushExtentReports();
	}


	@Parameters({"browserName"})
	@AfterClass(alwaysRun = true) 
	public void closebrowser(@Optional("Chrome")String browserName) {
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//          try {
		//            } finally {

		objSetup.tearDown(test1, driver, CSVWriter, URL, ApplicationName, DeploymentType, this.getClass().getSimpleName(), browserName); 
		//          }

	}

}
