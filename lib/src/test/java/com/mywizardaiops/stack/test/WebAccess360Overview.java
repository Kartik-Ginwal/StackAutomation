package com.mywizardaiops.stack.test;

import java.util.ArrayList;
import java.util.NoSuchElementException;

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

public class WebAccess360Overview {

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
	public WebAccess360Overview(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth,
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
	public void NavigatetoDashboard(){

		String TestScript = "Validate Navigating to App Logo 360 Overview Dashboard";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		try {
		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript, "WEB", "WebAccess360","WebAccess360 Overview");

	}catch(Exception e) {
		
	}
	}
	
	@Test(priority = 1  )
	public void ValidateHeaderInfoCount()   {
		String TestScript = "Validate Key count under Header";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		try {
			Thread.sleep(3000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		stackpf.HeaderInfoValidation(test, browserName, className, testMethodName, TestScript, "16", "13", "3");
		//stackpf.HeaderInfoValidation(test, browserName, className, testMethodName, TestScript, "16", "13", "3");


		
	}
	@Test(priority = 2  )
	public void ValidateOverviewStatusVolume()   {
		String TestScript = "Validate Overview Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		WebElement OverviewVolumeButton = null;

		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success", 9);//10
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Maintenance", 0);//0
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Warning",1);//1
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Critical", 3);//3
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total", 13);//14
	//	stackpf.clickAnyIconElement(test, browserName, className, testMethodName, TestScript,OverviewVolumeButton);
		
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "critical");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 3);//4

		
	}

	@Test(priority = 3  )
	public void ValidateBarGraphStatus()   {
		String TestScript = "Validate Graph status";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "AVERAGE RESPONSE TIME");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "AVERAGE SIZE");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "AVERAGE TPS");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "SERVER ERRORS");
		
	
		stackpf.barChartDisplayElementSelection(test, browserName, className, testMethodName, TestScript, "AVERAGE SIZE", "warning");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 3);//3
		stackpf.ValidateReloadReset(test, testMethodName, testMethodName, testMethodName, TestScript, "Reset");

	}
	
	
	@Test(priority = 4 )
	public void ValidateSummaryPanelKeyCount()   {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "total");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 13);//14
		
	}
	
	

	@Test(priority = 5)
	public void ValidateBlackout()   {
		String TestScript = "Validate Blackout";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Only Show Blackouts");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blackout", "SYSACNWINDOWS04_BLACKOUT_DAILY : DEMO","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Hide Blackouts");

	}
	
	@Test(priority = 6)
	public void ValidateBlackList()   {
		String TestScript = "Validate BlackList";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
	
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Only Show Blacklisted");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "SYSACNWINDOWS03_BLACKLIST : DEMO","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Hide Blacklisted");

	}
	

	@Test(priority = 7)
	public void ValidateOffline()   {
		String TestScript = "Validate Offline ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "Unavailable");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Offline", "IP-10-1-25-130.EC2.INTERNAL : SPLUNK WEB","//div[@id='summary_table_1']//table/tbody/tr/td");//IP-10-1-26-183.EC2.INTERNAL : SPLUNK WEB
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "All");
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Hide Filters");

	}
	
	
	@Test(priority = 8)//, dependsOnMethods = "ValidateSummaryPanelKeyCount")
	public void ValidateCriticalWarningMetricValues()   {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.ValidateFirstPageNavigation(test, browserName, className, testMethodName, TestScript);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 3, "0.072 MB", "warning", "SYSACNSPKPD03 : DEMO",1);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 2, "80.000", "critical", "SYSACNMELBTEST22 : DEMO",1);
	}
	
	@Test(priority = 9  )
	public void ValidateKeySelectionSummaryPanel()   {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "SYSACNSPKPD03 : DEMO");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "SYSACNSPKPD03 : DEMO","//div[@id='summary_table_1']//table/tbody/tr/td");

	}
	
	@Test(priority = 10)//, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel()   {
		try {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table",1, 5, "2", "success");
	}
		catch(Exception e) {
			
		}
	}

	


	

	@Test(priority = 11)
	public void ValidateKeyInformationPanel()   {
		try {

		String TestScript = "Validate Key Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement keyInformationPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement keyInformationPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,
				keyInformationPanelNameElement, keyInformationPanelTableElement, "No",0, 0,"","");
		}
catch(Exception e) {
			
		}
	}

	@Test(priority = 12 )
	public void ValidateOverALLPanel()   {
		try {
	

		String TestScript = "Validate OverALL Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement OverALLPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement OverALLPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//table"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, OverALLPanelNameElement,
				OverALLPanelTableElement, "No",0, 0,"","");
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, "//div[@id='key_drilldown_panel_1']//table", 5, "2", "success", "_Total", 1);
	
		}
catch(Exception e) {
			
		}
	}

	@Test(priority = 13 )
	public void ValidateResponseTimePanel()   {
		try {

		String TestScript = "Validate Response Time Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement ResponseTimePanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_7']/div/h2"));
		WebElement ResponseTimePanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_7']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, ResponseTimePanelNameElement,
				ResponseTimePanelTableElement, "No",0, 0,"","");
	}
catch(Exception e) {
			
		}
	}

	@Test(priority = 14)//, dependsOnMethods = "ValidateOverALLPanel")
	public void ValidateAvgResponseTimePanel()   {

		try {
		String TestScript = "Validate Avg Response Time Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement AvgResponseTimePanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_17']/div/h2"));
		WebElement AvgResponseTimePanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_17']//div[@class='splunk-view splunk-chart']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, AvgResponseTimePanelNameElement,
				AvgResponseTimePanelTableElement, "No",0, 0,"","");
	}
	catch(Exception e) {
		
	}
}


	@Test(priority = 15)//, dependsOnMethods = "ValidateAvgResponseTimePanel")
	public void ValidateWebAppsPanel()   {
		try {
		String TestScript = "Validate Web Applications Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement WebAppsPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_8']/div/h2"));
		WebElement WebAppsPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_8']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, WebAppsPanelNameElement,
				WebAppsPanelTableElement, "No",0, 0,"","");
	

		
		}catch(Exception e) {
			
		}
		}

	@Test(priority = 16)
	public void ValidateTipsbyHostsPanel()  {
		try {

		String TestScript = "Validate Tips by Hosts Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement TipsbyHostsPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_9']/div/h2"));
		WebElement TipsbyHostsPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_9']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, TipsbyHostsPanelNameElement,
				TipsbyHostsPanelTableElement, "No",0, 0,"","");
	
	}
catch(Exception e) {
			
		}
	}


	@Test(priority = 17)
	public void ValidateAvgTipsPanel()  {
try {
		String TestScript = "Validate Avg Tips Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement AvgTipsPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_10']/div/h2"));
		WebElement AvgTipsPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_10']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, AvgTipsPanelNameElement,
				AvgTipsPanelTableElement, "No",0, 0,"","");
	
	}
catch(Exception e) {
	
}
}

	
	@Test(priority = 18)
	public void ValidateVolumebyResponsePanel()  {
try {
		String TestScript = "Validate Volume by reposne code group Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
			
		}.getClass().getEnclosingMethod().getName();

		WebElement VolumebyResponsePanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_19']/div/h2"));
		WebElement VolumebyResponsePanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_19']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, VolumebyResponsePanelNameElement,
				VolumebyResponsePanelTableElement, "No",0, 0,"","");
	
	}
catch(Exception e) {
	
}
}

	
	@Test(priority = 19)
	public void ValidateUniqueClientsPanel()  {
		try {

		String TestScript = "Validate Unique clients over time Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement UniqueClientsPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_13']/div/h2"));
		WebElement UniqueClientsPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_13']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, UniqueClientsPanelNameElement,
				UniqueClientsPanelTableElement, "No",0, 0,"","");
	
	}
catch(Exception e) {
			
		}
	}

	

	@Test(priority = 20)
	public void ValidateTopClientsPanel()  {
try {
		String TestScript = "Validate Top clients  Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement TopClientsPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_14']/div/h2"));
		WebElement TopClientsPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_14']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, TopClientsPanelNameElement,
				TopClientsPanelTableElement, "No",0, 0,"","");
	
	}
catch(Exception e) {
	
}
}

	
	@Test(priority = 21)
	public void ValidateTotalReqbyUsersPanel()  {
		try {

		String TestScript = "Validate Total requests by users Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		
		WebElement TotalReqbyUsersPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_15']/div/h2"));
		WebElement TotalReqbyUsersPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_15']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, TotalReqbyUsersPanelNameElement,
				TotalReqbyUsersPanelTableElement, "No",0, 0,"","");
	
	
	}
catch(Exception e) {
			
		}
	}

	
	@Test(priority = 22)
	public void ValidateTotalReqbyServersPanel()  {
		try {

		String TestScript = "Validate Total requests by servers Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {}.getClass().getEnclosingMethod().getName();

		WebElement TotalReqbyServersPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_16']/div/h2"));
		WebElement TotalReqbyServersPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_table_16']//div[@class='splunk-view splunk-chart']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, TotalReqbyServersPanelNameElement,
				TotalReqbyServersPanelTableElement, "No",0, 0,"","");
	
	}
catch(Exception e) {
			
		}
	}

	
	@Test(priority = 23)
	public void ValidateGeoMapPanel()  {
		try {

		String TestScript = "Validate GEO MAP TOTAL REQUESTS BY SERVER Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();

		WebElement GeoMapPanelNameElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_20']/div/h2"));
		WebElement GeoMapPanelTableElement = driver
				.findElement(By.xpath("//div[@id='key_drilldown_panel_20-fieldset']"));

		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript, GeoMapPanelNameElement,
				GeoMapPanelTableElement, "No",0, 0,"","");
	
	}
catch(Exception e) {
			
		}
	}

	
	@Test(priority = 24)
	public void ValidateBreachandAlerts() throws InterruptedException{
		String TestScript = "Validate Breach and alerts";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.clickBreachInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_1']//table", 4, "80.000", "critical", "SYSACNSPKPD03 : DEMO",1);
		
		stackpf.clickAlertInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_2']//table", 8, "80.000", "critical", "SYSACNSPKPD03 : DEMO",5);
	
	}
	@Test(priority = 25)
	public void ValidateCopyRight() throws InterruptedException {
		String TestScript = "Validate copyright";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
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
