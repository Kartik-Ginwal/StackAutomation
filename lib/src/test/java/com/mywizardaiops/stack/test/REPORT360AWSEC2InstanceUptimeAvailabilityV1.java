package com.mywizardaiops.stack.test;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Locale;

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

public class REPORT360AWSEC2InstanceUptimeAvailabilityV1 {
	
	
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
	public REPORT360AWSEC2InstanceUptimeAvailabilityV1(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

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
		splunk.clickApp(test, browserName,className, DeploymentType, "GenWizard Stack Monitoring Suite", "Stack Homepage | GenWizard");

		//splunk.clickApp(test, browserName,className, DeploymentType, "GenWizard Stack Monitoring Suite", "Stack Homepage | GenWizard");

	}


	@Test(priority = 0)
	public void NavigatetoDashboard  () {
		String TestScript = "Validate  Navigating to Dashboard";
		  ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.NavigatetoSubDashboard(test, browserName, className, testMethodName, TestScript,"OPS REPORTS", "Availability Reports",  "Availability V1","REPORT360 AWS EC2 Instance Uptime - Availability Dashboard V1");

	}
	
	
	
	@Test(priority = 1  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='app_picker_input']", "SelectApp", "URL360");
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "DEMOHOST09A");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "DEMOHOST09A","//div[@id='summary_table_1']//table/tbody/tr/td");

	}
	
	@Test(priority = 2, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = null;
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		//stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']//table",4, "%", "success", "DEMOHOST09A",1);
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table",1, 4, "%", "success");
	}
	
	@Test(priority = 3)
	public void ValidateHostInformationPanel() {
		String TestScript = "Validate Host Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement serverDetailsPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement serverDetailsPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,serverDetailsPanelNameElement, serverDetailsPanelTableElement, "No",0,0, "","");
	}
	
	@Test(priority = 4, enabled=false)
	public void ValidateServerDetailsPanel() {
		String TestScript = "Validate Server Details Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement serverDetailsPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_server_panel_1']/div/h2"));
		WebElement serverDetailsPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_server_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,serverDetailsPanelNameElement, serverDetailsPanelTableElement, "No",0,0, "","");
	}
	
	@Test(priority = 5)
	public void ValidateMetricInformationPanel() {
		String TestScript = "Validate Metric Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "Metric Information (Report360 AWS/EC2 : Status Check Failed)");
	}
	
	@Test(priority = 6)
	public void ValidateMonthSelectionHeader() {
		String TestScript = "Validate date month yaer in Panel Header Text";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		String monthYear = "";
		try {
			LocalDate today = LocalDate.now();
			LocalDate previousMonthDate = today.minusMonths(2);
			String premonth = previousMonthDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH).toUpperCase();
			int year = today.getYear();
			int premonthlastDay = previousMonthDate.lengthOfMonth();
			//DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMM yyyy", Locale.ENGLISH);
			LocalDate currentMonthDate = today.minusMonths(1);
			String formattedDate = currentMonthDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH).toUpperCase();
			int crtmonthlastDay = currentMonthDate.lengthOfMonth();
			
			//String formattedDate = today.format(formatter).toUpperCase();
			monthYear = premonthlastDay+" "+premonth+" "+year+" TO "+crtmonthlastDay+" "+formattedDate+" "+2025;
			System.out.println(monthYear);
			
		} catch (Exception expf) {
			monthYear = "31 JANUARY 2025 to 28 FEBRUARY 2025";
		}
		
		
		//stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		//stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='month_time_frame']", "SelectMonth", "Jan 2025");
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='panel1']//h2[@class='panel-title']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, null,monthYear,0, 0, null, null);
		
	}
	
	
	@Test(priority = 7, enabled=false)
	public void ValidateSelectAppSummarydata() {
		String TestScript = "Validate  Select Application and Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		stackpf.RemoveSelectedKey(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "remove", "DEMOHOST09A");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='app_picker_input']", "SelectApp", "API360");
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']//table",2, "URL REST API : Overall Status", null, "https://www.apple.com/api",1);
		
		
	}
	
	@Test(priority = 9)
	public void ValidateCopyRight() throws InterruptedException {
		String TestScript = "Validate copyright";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		stackpf.ValidateCopyRight(test, browserName, className, testMethodName, TestScript,"2001-2025 Accenture. All Rights Reserved. Powered By Accenture.");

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
