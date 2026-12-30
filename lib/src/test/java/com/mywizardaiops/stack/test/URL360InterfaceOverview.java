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



public class URL360InterfaceOverview {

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
	public URL360InterfaceOverview(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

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
		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript,"WEB", "URL360",  "URL360 Overview");

	}
	
	@Test(priority = 1  )
	public void ValidateHeaderInfoCount() {
		String TestScript = "Validate Key count under Header";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		stackpf.HeaderInfoValidation(test, browserName, className, testMethodName, TestScript, "7", "6", "1");//10, 9, 1


		
	}
	@Test(priority = 2  )
	public void ValidateOverviewStatusVolume() {
		String TestScript = "Validate Overview Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		WebElement OverviewVolumeButton = null;

		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success", 0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Maintenance", 1);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Warning",0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Critical", 4);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total", 5);
		//stackpf.clickAnyIconElement(test, browserName, className, testMethodName, TestScript,OverviewVolumeButton);
		
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "maintenance");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);

		
	}

	@Test(priority = 3  )
	public void ValidateBarGraphStatus() {
		String TestScript = "Validate Graph status";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "URL HEALTH");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "INTERFACE STATE");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "RESPONSE TIME");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "RESPONSE CODE");
	
		stackpf.barChartDisplayElementSelection(test, browserName, className, testMethodName, TestScript, "INTERFACE STATE", "critical");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);

	}
	
	
	@Test(priority = 4 )
	public void ValidateSummaryPanelKeyCount() {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "total");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 5);
		
	}
	
	

	@Test(priority = 5)
	public void ValidateBlackout() {
		String TestScript = "Validate Blackout";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Only Show Blackouts");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blackout", "https://blackout-url.com","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Hide Blackouts");

	}
	
	@Test(priority = 6)
	public void ValidateBlackList() {
		String TestScript = "Validate BlackList";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
	
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Only Show Blacklisted");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "https://blacklisted-url.com","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Hide Blacklisted");

	}
	

	@Test(priority = 7)
	public void ValidateOffline() {
		String TestScript = "Validate Offline ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "Unavailable");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Unavilable", "https://www.site-not-reachable.com","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "All");
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Hide Filters");

	}
	
	
	@Test(priority = 8 )
	public void ValidateCriticalWarningMetricValues() {
		String TestScript = "Validate  Summary Panel Critical Warning Metric Values";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 7, "TBC", "maintenance", "https://www.apple.com",1);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 5, "2.100", "warning", "https://www.microsoft.com/en-in/",1);
	}
	
	
	
	
	@Test(priority = 9  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "https://www.microsoft.com/en-in/");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "https://www.microsoft.com/en-in/","//div[@id='summary_table_1']//table/tbody/tr/td");

	}
	
	@Test(priority = 10) //, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table",1, 6, "200", "success");
	}



	@Test(priority = 11)
	public void ValidateURLInformationPanel() {
		String TestScript = "Validate  URL Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement URLInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement URLInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,URLInformationPanelNameElement, URLInformationPanelTableElement, "No",0,0,"","");
		}



	@Test(priority = 12)
	public void ValidateOverALLPanel() {
		String TestScript = "Validate OverALL Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement OverALLPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement OverALLPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,OverALLPanelNameElement, OverALLPanelTableElement, "No",0,0,"","");
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='key_drilldown_panel_1']//table", 3, "Reachable", "success", "https://www.microsoft.com/en-in/",1);

	}

	@Test(priority = 13)
	public void ValidatereportPercentageAvailabilityPanel() {
		String TestScript = "Validate reportPercentageAvailability Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement reportPercentageAvailabilityPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']/div/h2"));
		WebElement reportPercentageAvailabilityPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,reportPercentageAvailabilityPanelNameElement,reportPercentageAvailabilityPanelTableElement, "No",0,0,"","");
	}
	
	

	@Test(priority = 14)
	public void ValidateSSLCERTIFICATEEXPIRYPanel() {
		String TestScript = "Validate SSL CERTIFICATE EXPIRY Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement reportPercentageAvailabilityPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_3']/div/h2"));
		WebElement reportPercentageAvailabilityPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_3']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,reportPercentageAvailabilityPanelNameElement,reportPercentageAvailabilityPanelTableElement, "No",0,0,"","");
	}

	@Test(priority = 15)// , dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateEndPointPanel() {
		String TestScript = "Validate EndPoint URL panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "End Point URL Validation", "https://www.microsoft.com/en-in/","//div[@id='instance_filter_input']//span[@data-test='label']");

	}
	@Test(priority = 16)
	public void ValidateResponseTimePanel() {
		String TestScript = "Validate ResponseTime Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ResponseTimePanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_title']/div/h2"));
		WebElement ResponseTimePanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_title-fieldset']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ResponseTimePanelNameElement, ResponseTimePanelTableElement, "No",0,0,"","");	
	}
	@Test(priority = 17)
	public void ValidateURLPanel() {
		String TestScript = "Validate URL Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement reportPercentageAvailabilityPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_title3']/div/h2"));
		WebElement reportPercentageAvailabilityPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_title3']//span[@data-test='label']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,reportPercentageAvailabilityPanelNameElement,reportPercentageAvailabilityPanelTableElement, "No",1,0,"https://www.microsoft.com/en-in/","");
	}
	
	@Test(priority = 16)
	public void ValidateMaxResponseTimePanel() {
		String TestScript = "Validate Max ResponseTime Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement MaxResponseTimePanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_2']/div/h2"));
		WebElement MaxResponseTimePanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_2']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,MaxResponseTimePanelNameElement, MaxResponseTimePanelTableElement, "No",0,0,"","");
		
	}

	@Test(priority = 17)
	public void ValidateMinResponseTimePanel() {
		String TestScript = "Validate Max ResponseTime Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement MinResponseTimePanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_3']/div/h2"));
		WebElement MinResponseTimePanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_3']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,MinResponseTimePanelNameElement, MinResponseTimePanelTableElement, "No",0,0,"","");
		}

	@Test(priority = 18)
	public void ValidateAvgResponseTimePanel() {
		String TestScript = "Validate Avg ResponseTime Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement AvgResponseTimePanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_4']/div/h2"));
		WebElement AvgResponseTimePanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_4']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,AvgResponseTimePanelNameElement, AvgResponseTimePanelTableElement, "No",0,0,"","");
		}

	@Test(priority = 19)
	public void ValidateLatestResponseTimePanel() {
		String TestScript = "Validate Latest ResponseTime Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement LatestResponseTimePanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_5']/div/h2"));
		WebElement LatestResponseTimePanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_5']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,LatestResponseTimePanelNameElement,LatestResponseTimePanelTableElement, "No",0,0,"","");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Latest ResponseTime Validation", "2.100","//div[@id='key_drilldown_table_custom_5']//*[@class='single-result']");
	
	}

	@Test(priority = 20)
	public void ValidateResponseTimeGraphPanel() {
		String TestScript = "Validate ResponseTime Graph Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ResponseTimePanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_6']/div/h2"));
		WebElement ResponseTimePanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_6']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ResponseTimePanelNameElement, ResponseTimePanelTableElement, "No",0,0,"","");	
	}



	@Test(priority = 21)
	public void ValidateURLHealthPanel() {
		String TestScript = "Validate URLHealth Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement URLHealthPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_title1']/div/h2"));
		WebElement URLHealthPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_title1-fieldset']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,URLHealthPanelNameElement, URLHealthPanelTableElement, "No",0,0,"","");	
	}
	
	@Test(priority = 22, enabled=false)
	public void ValidatePercentAvailbilityPanel() {
		String TestScript = "Validate %Availbility  Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement PercentAvailbilityPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_7']/div/h2"));
		WebElement PercentAvailbilityPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_7']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,PercentAvailbilityPanelNameElement, PercentAvailbilityPanelTableElement, "No",0,0,"","");	
	}
	
	@Test(priority = 23)
	public void ValidateResponseCodesPanel() {
		String TestScript = "Validate RESPONSE CODES  Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ResponseCodesPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_8']/div/h2"));
		WebElement ResponseCodesPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_8']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ResponseCodesPanelNameElement, ResponseCodesPanelTableElement, "No",0,0,"","");	
	}

	@Test(priority = 24)
	public void ValidateTextMatchPanel() {
		String TestScript = "Validate TextMatch Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement TextMatchPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_9']/div/h2"));
		WebElement TextMatchPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_9']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,TextMatchPanelNameElement, TextMatchPanelTableElement, "No",0,0,"","");	
	}
	
	
	@Test(priority = 25)
	public void ValidateTextMatchPanel1() {
		String TestScript = "Validate TextMatch Panel1";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement TextMatchPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_custom_10']/div/h2"));
		WebElement TextMatchPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_table_custom_10']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,TextMatchPanelNameElement, TextMatchPanelTableElement, "No",0,0,"","");	
	}
	

	
	@Test(priority = 26)
	public void ValidateBreachandAlerts() throws InterruptedException {
		String TestScript = "Validate Breach and alerts";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.clickBreachInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_1']//table", 4, "-40", "critical", "https://www.microsoft.com/en-in/",1);
		
		stackpf.clickAlertInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
	//	stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_2']//table", 8, "2.100", "warning", "https://www.microsoft.com/en-in/",5);
	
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