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

public class SST360ReportingOverview {
	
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
	public SST360ReportingOverview(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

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
		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript,"UX", "SST360 - Reporting",  "SST360 - Reporting Overview");

	}
	
	@Test(priority = 2  )
	public void ValidateOverviewStatusVolume() {
		String TestScript = "Validate Overview Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		WebElement successIconButton = null;

		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success", 0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Maintenance", 0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Warning",0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Critical", 13);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total", 13);
		//stackpf.clickAnyIconElement(test, browserName, className, testMethodName, TestScript,successIconButton);
		
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "critical");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 13);

		
	}

	@Test(priority = 3  )
	public void ValidateBarGraphStatus() {
		String TestScript = "Validate Graph status";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "RESPONSE TIME");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "% SLA PASS RATE");

	
		stackpf.barChartDisplayElementSelection(test, browserName, className, testMethodName, TestScript, "RESPONSE TIME", "critical");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 6);

	}
	
	
	@Test(priority = 4 )
	public void ValidateSummaryPanelKeyCount() {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.ValidateReloadReset(test, testMethodName, testMethodName, testMethodName, TestScript, "Reset");
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "total");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 13);
		
	}
	
	

	@Test(priority = 5)
	public void ValidateBlackout() {
		String TestScript = "Validate Blackout";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Only Show Blackouts");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blackout", "DEFAULT_HOST : DEMO_APP2_TEXT_MATCH_CACHED_GUI","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Hide Blackouts");

	}
	
	@Test(priority = 6)
	public void ValidateBlackList() {
		String TestScript = "Validate BlackList";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
	
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Only Show Blacklisted");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "DEFAULT_HOST : DEMO_APP2_TEXT_MATCH_CACHED_GUI_BLACKLIST","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Hide Blacklisted");

	}
	

	@Test(priority = 7,enabled=false)
	public void ValidateOffline() {
		String TestScript = "Validate Offline ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "Offline");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "online", "OFFLINEHOST","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "All");
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Hide Filters");

	}
	
	
	@Test(priority = 8 )
	public void ValidateCriticalWarningMetricValues() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']//table",6, "100 % (demo_sap_gateway1)", "critical", "DEFAULT_HOST : DEMO_SAP_GATEWAY1",1);
	}
	
	@Test(priority = 9,enabled=false)
	public void ValidateSubPanels() {
		String TestScript = "Validate subpanels";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "CPU", 2);
		//stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "Physical Disk", 5);
		stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "Overall", 1);

	}
	
	@Test(priority = 10  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "DEFAULT_HOST : DEMO_ORACLE_CLOUD_OAC");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "DEFAULT_HOST : DEMO_ORACLE_CLOUD_OAC","//div[@id='summary_table_1']//table/tbody/tr/td");

	}
	
	@Test(priority = 11, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table",1, 6, "100 % (demo_oracle_cloud_oac)", "critical");
	}
	
	@Test(priority = 12)
	public void ValidatehostInformationPanel() {
		String TestScript = "Validate  host Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement hostInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement hostInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,hostInformationPanelNameElement, hostInformationPanelTableElement, "No",0,0, "","");

	}

	@Test(priority = 13)
	public void ValidateserverDetailsPanel() {
		String TestScript = "Validate Transaction Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement serverDetailsPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_2']/div/h2"));
		WebElement serverDetailsPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_2']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,serverDetailsPanelNameElement, serverDetailsPanelTableElement, "No",0,0, "","");
	}

	@Test(priority = 14)
	public void ValidateOverAllPanel() {
		String TestScript = "Validate Overall Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement GeneralPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement GeneralPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,GeneralPanelNameElement, GeneralPanelTableElement, "No",0,0, "","");
	}

	@Test(priority = 15)
	public void ValidateResponseTimePanel() {
		String TestScript = "Validate Response Time Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "Response Time (Sec)");	
	}

	@Test(priority = 16)
	public void ValidateSLAPassRatePanel() {
		String TestScript = "Validate % SLA Pass Rate Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.ValidateLineGraphPanel(test, browserName, className, testMethodName, TestScript, "% SLA Pass Rate");
	}



	
	@Test(priority = 20)
	public void ValidateBreachandAlerts() throws InterruptedException {
		String TestScript = "Validate Breach and alerts";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.clickBreachInformation(test, browserName, className, testMethodName, TestScript);
		//stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_1']//table", 3, "SST Reporting : Response Time (Sec)", "critical", "DEFAULT_HOST : DEMO_ORACLE_CLOUD_OAC",1);

		Thread.sleep(5000);
		stackpf.clickAlertInformation(test, browserName, className, testMethodName, TestScript);
		//stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_2']//table", 8, "67.50", "warning", "SYSACNWINDOWS01",5);

	}
	@Test(priority = 21)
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
