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

public class WebAnalyser360Overview  {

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
	public WebAnalyser360Overview(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth,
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
		splunk.clickApp(test, browserName,className, DeploymentType, "GenWizard Stack Monitoring Suite", "Stack Homepage  | GenWizard");

	}

	@Test(priority = 0)
	public void NavigatetoDashboard() {

		String TestScript = "Validate Navigating to App Logo 360 Overview Dashboard";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript, "UX", "WebAnalyser360","WebAnalyser360 Overview");

	}


	@Test(priority = 1  )
	public void ValidateHeaderInfoCount() {
		String TestScript = "Validate Key count under Header";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		stackpf.HeaderInfoValidation(test, browserName, className, testMethodName, TestScript, "3", "2", "1");//18,12,6


		
	}
	@Test(priority = 2  )
	public void ValidateOverviewStatusVolume() {
		String TestScript = "Validate Overview Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		WebElement OverviewVolumeButton = null;

		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success", 0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Maintenance", 0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Warning",1);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Critical", 1);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total", 2);
	//	stackpf.clickAnyIconElement(test, browserName, className, testMethodName, TestScript,OverviewVolumeButton);
		
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "critical");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);

		
	}

	@Test(priority = 3  )
	public void ValidateBarGraphStatus() {
		String TestScript = "Validate Graph status";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "TRANSACTION HEALTH");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "TRANSACTION DURATION");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "RESPONSE CODE COUNT");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "CERTIFICATE EXPIRY");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "TRANSACTION STATUS");
	
		stackpf.barChartDisplayElementSelection(test, browserName, className, testMethodName, TestScript, "RESPONSE CODE COUNT", "warning");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 2);
		stackpf.ValidateReloadReset(test, testMethodName, testMethodName, testMethodName, TestScript, "Reset");

	}
	
	
	@Test(priority = 4 )
	public void ValidateSummaryPanelKeyCount() {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "total");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 2);
		
	}
	
	

	@Test(priority = 5)
	public void ValidateBlackout() {
		String TestScript = "Validate Blackout";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Only Show Blackouts");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blackout", "WA-DEMO02_BLACKOUT_DAILY : AMAZON","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Hide Blackouts");

	}
	
	@Test(priority = 6)
	public void ValidateBlackList() {
		String TestScript = "Validate BlackList";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
	
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Only Show Blacklisted");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "WA-DEMO02_BLACKLIST : AMAZON","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Hide Blacklisted");

	}
	

	@Test(priority = 7)
	public void ValidateOffline() {
		String TestScript = "Validate Offline ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "Unavailable");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Offline", "WA-DEMO01 : SAMSUNG_SHOP","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "All");
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Hide Filters");

	}
	
	
	@Test(priority = 8, dependsOnMethods = "ValidateSummaryPanelKeyCount")
	public void ValidateCriticalWarningMetricValues() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//stackpf.ValidateFirstPageNavigation(test, browserName, className, testMethodName, TestScript);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 3, "186.054", "warning", "WA-DEMO01 : APPLE_SHOP",1);
	}
	
	@Test(priority = 9  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "WA-DEMO01 : APPLE_SHOP");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "WA-DEMO01 : APPLE_SHOP","//div[@id='summary_table_1']//table/tbody/tr/td");

	}
	
	@Test(priority = 10, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel() {
		try {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table", 1,4, "3 (3xx)", "warning");
	}
		catch(Exception e) {
			
		}
	}

	


	
	
	

	@Test(priority = 11)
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

	@Test(priority = 12)
	public void ValidateOverALLPanel() {
	
		String TestScript = "Validate OverALL Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		try {
		WebElement OverALLPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement OverALLPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, OverALLPanelNameElement,OverALLPanelTableElement, "No",0, 0,"","");
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, "//div[@id='key_drilldown_panel_1']//table", 4, "0", "success", "_Total", 1);
		}catch(Exception e) {
		System.out.println("No Data available");
		CSVWriter.ExtentReporting(browserName, className, testMethodName,"barChartDisplayCheckFail", test, TestScript, TestScript,  TestScript,  TestScript, "Data  is  not displayed", "Fail","Yes");

		}
	}


	@Test(priority = 13)
	public void ValidatereportPercentageAvailabilityPanel() {
		try {
		String TestScript = "Validate reportPercentageAvailability Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement reportPercentageAvailabilityPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']/div/h2"));
		WebElement reportPercentageAvailabilityPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,reportPercentageAvailabilityPanelNameElement,reportPercentageAvailabilityPanelTableElement, "No",0,0,"","");
	}
catch(Exception e) {
			
		}
	}


	@Test(priority = 14)
	public void ValidateConsoleLog() {
try {
		String TestScript = "Validate Console Log Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ConsoleLogNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_3']/div/h2"));
		WebElement ConsoleLogTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_3']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ConsoleLogNameElement,ConsoleLogTableElement, "No",0,0,"","");
	}
catch(Exception e) {
	
}
}


	@Test(priority = 15)
	public void ValidateResponseStatus() {
		try {

		String TestScript = "Validate RESPONSE STATUS Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ResponseStatusNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_4']/div/h2"));
		WebElement ResponseStatusTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_4']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ResponseStatusNameElement,ResponseStatusTableElement, "No",0,0,"","");
	}
catch(Exception e) {
			
		}
	}

	@Test(priority = 16)
	public void ValidateTransactionPageDuration() {
try {
		String TestScript = "Validate TRANSACTION PAGE DURATION Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement TransactionPageDurationNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_5']/div/h2"));
		WebElement TransactionPageDurationTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_5']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,TransactionPageDurationNameElement,TransactionPageDurationTableElement, "No",0,0,"","");
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, "//div[@id='key_drilldown_panel_5']//table", 2, "10.043", "success", "01 - Homepage", 1);
	}
catch(Exception e) {
	
}
}


	@Test(priority = 17)
	public void ValidateCertificateExpiry() {
try {
		String TestScript = "Validate CERTIFICATE EXPIRY Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement CertificateExpiryNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_6']/div/h2"));
		WebElement CertificateExpiryTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_6']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,CertificateExpiryNameElement,CertificateExpiryTableElement, "No",0,0,"","");
	}
catch(Exception e) {
	
}
}

	@Test(priority = 18)
	public void ValidateTransactionOverview() {
		try {

		String TestScript = "Validate TRANSACTION OVERVIEW Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement TransactionOverviewNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_1']/div/h2"));
		WebElement TransactionOverviewTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_1-fieldset']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,TransactionOverviewNameElement,TransactionOverviewTableElement, "No",0,0,"","");
	}
catch(Exception e) {
			
		}
	}

	@Test(priority = 19)
	public void ValidateTransactionDuration(){
try {
		String TestScript = "Validate TRANSACTION DURATION OVER TIME (SEC) Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement TransactionDurationNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_3']/div/h2"));
		WebElement TransactionDurationTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_3']//div[@class='panel-element-row']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,TransactionDurationNameElement,TransactionDurationTableElement, "No",0,0,"","");
	}
catch(Exception e) {
	
}
}


	@Test(priority = 20)
	public void ValidatePageEventTimeleinePanel(){
		try {

		String TestScript = "Validate PAGE EVENT TIMELINE Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement PageEventTimeleinePanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_4']/div/h2"));
		WebElement PageEventTimeleinePanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_4']//div[@class='panel-element-row']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,PageEventTimeleinePanelNameElement,PageEventTimeleinePanelTableElement, "No",0,0,"","");
	}
catch(Exception e) {
			
		}
	}

	
	@Test(priority = 21)
	public void ValidateTransactionScreenshotsPanel(){
		try {

		String TestScript = "Validate TRANSACTION SCREENSHOTS Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement TransactionScreenshotsPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_5']/div/h2"));
		WebElement TransactionScreenshotsPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_5']//div[@class='panel-element-row']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,TransactionScreenshotsPanelNameElement,TransactionScreenshotsPanelTableElement, "No",0,0,"","");
	}
catch(Exception e) {
			
		}
	}

	
	@Test(priority = 22)
	public void ValidateCountOfResponseHTTPPanel(){
try {
		String TestScript = "Validate COUNT OF RESPONSE HTTP STATUS CODE GROUPS Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement CountOfResponseHTTPPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_6']/div/h2"));
		WebElement CountOfResponseHTTPPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_6']//div[@class='panel-element-row']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,CountOfResponseHTTPPanelNameElement,CountOfResponseHTTPPanelTableElement, "No",0,0,"","");
	}
catch(Exception e) {
	
}
}

	
	
	@Test(priority = 23)
	public void ValidateCountOfLogMsgPanel(){
		try {

		String TestScript = "Validate COUNT OF CONSOLE LOG MESSAGE LEVELS Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement CountOfLogMsgPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_7']/div/h2"));
		WebElement CountOfLogMsgPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_7']//div[@class='panel-element-row']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,CountOfLogMsgPanelNameElement,CountOfLogMsgPanelTableElement, "No",0,0,"","");
	}
catch(Exception e) {
			
		}
	}

	
	@Test(priority = 24)
	public void ValidateConsoleLogMsgByCategoryPanel(){
try {
		String TestScript = "Validate CONSOLE LOG MESSAGES BY CATEGORY Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ConsoleLogMsgByCategoryPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_8']/div/h2"));
		WebElement ConsoleLogMsgByCategoryPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_8']//div[@class='panel-element-row']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ConsoleLogMsgByCategoryPanelNameElement,ConsoleLogMsgByCategoryPanelTableElement, "No",0,0,"","");
	}
catch(Exception e) {
	
}
}

	

	@Test(priority = 25)
	public void ValidateResourceSourceDomainPanel(){
try {
		String TestScript = "Validate RESOURCE SOURCE DOMAIN TIMELINEPanel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ResourceSourceDomainPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_10']/div/h2"));
		WebElement ResourceSourceDomainPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_10']//div[@class='panel-element-row']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ResourceSourceDomainPanelNameElement,ResourceSourceDomainPanelTableElement, "No",0,0,"","");
	}
catch(Exception e) {
	
}
}

	
	
	
	@Test(priority = 26)
	public void ValidateBreachandAlerts() throws InterruptedException {
		String TestScript = "Validate Breach and alerts";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.clickBreachInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_1']//table", 4, "3", "warning", "WA-DEMO01 : APPLE_SHOP",1);
		
		stackpf.clickAlertInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
	//	stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_2']//table", 8, "3", "warning", "WA-DEMO01 : APPLE_SHOP",5);
	
	}
	@Test(priority = 27)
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
