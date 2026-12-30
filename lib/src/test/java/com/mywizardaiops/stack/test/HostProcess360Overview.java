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



public class HostProcess360Overview {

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
	public HostProcess360Overview(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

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
				
		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript,"PROCESS", "HOST PROCESS360",  "HOST PROCESS360 Overview");

	}


	@Test(priority = 1  )
	public void ValidateHeaderInfoCount() {
		String TestScript = "Validate Key count under Header";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		stackpf.HeaderInfoValidation(test, browserName, className, testMethodName, TestScript, "14", "12", "2");


		
	}
	@Test(priority = 2  )
	public void ValidateOverviewStatusVolume() {
		String TestScript = "Validate Overview Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement OverviewVolumeButton = null;

		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success", 5);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Maintenance", 1);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Warning",1);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Critical", 3);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total", 10);
	//	stackpf.clickAnyIconElement(test, browserName, className, testMethodName, TestScript,OverviewVolumeButton);
		
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "warning");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);

		
	}

	@Test(priority = 3  )
	public void ValidateBarGraphStatus() {
		String TestScript = "Validate Graph status";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "PROCESS HEALTH");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "PROCESSOR TIME");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "PRIVATE MEGABYTES");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "VIRTUAL MEGABYTES");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "PROCESS STATUS");;
		
	
		stackpf.barChartDisplayElementSelection(test, browserName, className, testMethodName, TestScript, "PROCESS HEALTH", "critical");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 2);

	}
	
	
	@Test(priority = 4 )
	public void ValidateSummaryPanelKeyCount() {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.ValidateReloadReset(test, testMethodName, testMethodName, testMethodName, TestScript, "Reset");
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "total");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 10);
		
	}
	
	

	@Test(priority = 5)
	public void ValidateBlackout() {
		String TestScript = "Validate Blackout";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Only Show Blackouts");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blackout", "SYSACNLINUX04_BLACKOUT_DAILY","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Hide Blackouts");

	}
	
	@Test(priority = 6)
	public void ValidateBlackList() {
		String TestScript = "Validate BlackList";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
	
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Only Show Blacklisted");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "SYSACNLINUX03_BLACKLIST","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Hide Blacklisted");

	}
	

	@Test(priority = 7)
	public void ValidateOffline() {
		String TestScript = "Validate Offline ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "Offline");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "offline", "SYSACNWINDOWS20_STATIC_LISTING","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "All");
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Hide Filters");

	}
	
	
	@Test(priority = 8, dependsOnMethods = "ValidateSummaryPanelKeyCount")
	public void ValidateCriticalWarningMetricValues() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		//stackpf.ValidateFirstPageNavigation(test, browserName, className, testMethodName, TestScript);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 6, "94.00 %", "warning", "SYSACNLINUX02",1);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 6, "97.00 %", "critical", "SYSACNLINUX01",1);
	}
	
	@Test(priority = 9)
	public void ValidateSubPanels() {
		String TestScript = "Validate subpanels";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "Linux", 2);
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_2']", 3);
		stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "Windows", 3);
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_3']", 6);

		stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "Overall", 1);
		

	}
	
	@Test(priority = 10  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "SYSACNLINUX01 : SSHD");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "SYSACNLINUX01","//div[@id='summary_table_1']//table/tbody/tr/td");

	}
	
	@Test(priority = 11, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table",1, 6, "97.00 %", "critical");
	}

	


	@Test(priority = 12)
	public void ValidatehostInformationPanel() {
		String TestScript = "Validate  host Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement hostInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement hostInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,hostInformationPanelNameElement, hostInformationPanelTableElement, "No",0,0,"","");

	}

	@Test(priority = 13)
	public void ValidateserverDetailsPanel() {
		String TestScript = "Validate serverDetails Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement serverDetailsPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_server_panel_1']/div/h2"));
		WebElement serverDetailsPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_server_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,serverDetailsPanelNameElement, serverDetailsPanelTableElement, "No",0,0,"","");
	}

	@Test(priority = 14)
	public void ValidateOverALLPanel() {
		String TestScript = "Validate OverALL Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement OverALLPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement OverALLPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,OverALLPanelNameElement, OverALLPanelTableElement, "No",0,0,"","");
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='key_drilldown_panel_1']//table", 3, "99", "success", "SYSACNLINUX01 : SSHD",1);

	}

	@Test(priority = 15)
	public void ValidatereportPercentageAvailabilityPanel() {
		String TestScript = "Validate reportPercentageAvailability Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement reportPercentageAvailabilityPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']/div/h2"));
		WebElement reportPercentageAvailabilityPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,reportPercentageAvailabilityPanelNameElement,reportPercentageAvailabilityPanelTableElement, "No",0,0,"","");
	}

	@Test(priority = 16)
	public void ValidateProcessInformationPanel() {
		String TestScript = "Validate  Process Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		WebElement ProcessInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_01']/div/h2"));
		WebElement ProcessInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_01']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ProcessInformationPanelNameElement, ProcessInformationPanelTableElement, "No",0,0,"","");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Value validation", "SYSACNLINUX01 : SSHD", "//div[@id='key_information_panel_01']//table//tbody/tr/td");
	}
	
	
	
	


	@Test(priority = 17)
	public void ValidateBreachandAlerts() throws InterruptedException {
		String TestScript = "Validate Breach and alerts";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.clickBreachInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_1']//table", 4, "97.00", "critical", "SYSACNLINUX01 : SSHD",1);
		
		stackpf.clickAlertInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
		//stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_2']//table", 8, "97.00 %", "critical", "SYSACNLINUX01 : SSHD",5);
	
	}
	
	@Test(priority = 18)
	public void ValidateCopyRight() throws InterruptedException {
		String TestScript = "Validate copyright";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
				System.out.println("**************** "+testMethodName+" ****************");
		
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