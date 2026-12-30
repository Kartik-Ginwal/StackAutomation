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

public class WebAnalyser360AvailabilityReport {
	
	
	WebDriver driver;
	CSVFileWriter CSVWriter;
	ExtentReports extent;
	ExtentTest test1;
	WebDriverWait wait;
	Object[][] objCSVWebDriver = null;
	StackCommonMethods_pagefactory stackpf;
	SplunkHomePageFactory splunk;
	General_methods GeneralFunctions;
	initialSetup objSetup;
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
	public WebAnalyser360AvailabilityReport(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth,
			String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername,
			String UserPassword) {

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

	@Parameters({ "browserName" })
	@BeforeClass(alwaysRun = true)
	public void launchURL(@Optional("Chrome") String browserName, ITestContext context) throws Throwable {
		extent = ExtentTests.ExtentReporter(context,className);
		test1 = extent.createTest("Test " + this.getClass().getSimpleName());
		ExtentTest test = test1.createNode("LoginMethod" + className);
		this.browserName = browserName;

		// extent = ExtentTests.ExtentReporter(context,className) ;
		// this.browserName = browserName;
		objSetup = new initialSetup(context,className);
		objCSVWebDriver = objSetup.setupNew(test, browserName, AppVersion, ApplicationName, ReleaseMonth,
				DeploymentType, URL, AdminUsername, Password, this.getClass().getSimpleName(), browserName,
				context);

		driver = (WebDriver) objCSVWebDriver[0][0];
		CSVWriter = (CSVFileWriter) objCSVWebDriver[0][1];

		// Navigating to Topology Page
		stackpf = new StackCommonMethods_pagefactory(driver, CSVWriter);
		splunk = new SplunkHomePageFactory(driver, CSVWriter);
		splunk.clickApp(test, browserName,className, DeploymentType, "GenWizard Stack Monitoring Suite", "Stack Homepage | GenWizard");

	}

	@Test(priority = 0)
	public void NavigatetoDashboard() {

		String TestScript = "Validate Navigating to WebAnalyser360 Availability Report Dashboard";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript, "UX", "WebAnalyser360","WebAnalyser360 Availability Report");

	}
	
	@Test(priority = 1  )
	public void ValidateOverviewStatusVolume() {
		String TestScript = "Validate Transactions Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		WebElement OverviewVolumeButton = null;
		
		stackpf.VisibilityOfElementCheck(test, browserName, className, testMethodName, TestScript,"element3");
		stackpf.TransactionDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total Transactions", 8);
		stackpf.TransactionDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success Transactions", 7);
		stackpf.TransactionDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Fail Transactions",1);
		
	}
	
	@Test(priority = 2 )
	public void ValidateSummaryPanelKeyCount() {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 8);
		
	}
	
	@Test(priority = 3, dependsOnMethods = "ValidateSummaryPanelKeyCount")
	public void ValidateCriticalWarningMetricValues() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//stackpf.ValidateFirstPageNavigation(test, browserName, className, testMethodName, TestScript);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 4, "0.00 %", "critical", "WA-DEMO01 : SAMSUNG_SHOP",1);
	}
	
	@Test(priority = 4  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "WA-DEMO01 : AMAZON");
		stackpf.VisibilityOfInfoBoxCheck(test, browserName, className, testMethodName, TestScript,"summary_table_1");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "WA-DEMO01 : AMAZON","//div[@id='summary_table_1']//table/tbody/tr/td");
		
	}
	
	@Test(priority = 5, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel() {
		try {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table", 1,4, "100 %", "success");
	}
		catch(Exception e) {
			
		}
	}
	

	@Test(priority = 6)
	public void ValidateTransactionInformationPanel() {

		String TestScript = "Validate Transaction Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		try {
		WebElement TransactionInformationPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement TransactionInformationPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,
				TransactionInformationPanelNameElement, TransactionInformationPanelTableElement, "No",0, 0,"","");

		}catch(Exception e) {
			e.printStackTrace();
			System.out.println("No Data available");
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"barChartDisplayCheckFail", test, TestScript, TestScript,  TestScript,  TestScript, "Data  is  not displayed", "Fail","Yes");

			
		}
		
	}
	
	@Test(priority = 7)
	public void ValidatePageEventTimeleinePanel(){
		try {

		String TestScript = "Validate METRIC INFORMATION % AVAILABILITY Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement PageEventTimeleinePanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement PageEventTimeleinePanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//div[@class='panel-element-row'][2]"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,PageEventTimeleinePanelNameElement,PageEventTimeleinePanelTableElement, "No",0,0,"","");
	}
catch(Exception e) {
			
		}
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
