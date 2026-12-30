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



public class Infra360HostOverview {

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
	public Infra360HostOverview(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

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
		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript,"INFRA", "INFRA360 HOST",  "INFRA360 HOST Overview");
		//stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript,"INFRA", "INFRA CLUSTER",  "INFRA360 HOST Cluster Overview");
		//driver.navigate().refresh(); 
		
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
		stackpf.HeaderInfoValidation(test, browserName, className, testMethodName, TestScript, "38", "34", "4");
		//stackpf.HeaderInfoValidation(test, browserName, className, testMethodName, TestScript, "22", "20", "2");


		
	}
	@Test(priority = 2  )
	public void ValidateOverviewStatusVolume() {
		String TestScript = "Validate Overview Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		WebElement OverviewVolumeButton = null;

		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success", 8);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Maintenance", 3);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Warning",17);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Critical", 6);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total", 34);
		//stackpf.clickAnyIconElement(test, browserName, className, testMethodName, TestScript,OverviewVolumeButton);
		
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "critical");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 6);

		
	}

	@Test(priority = 3  )
	public void ValidateBarGraphStatus() {
		String TestScript = "Validate Graph status";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "HOST HEALTH");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "CPU 15 MIN AVERAGE");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "MEMORY");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "SWAP");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "DISK");
	
		stackpf.barChartDisplayElementSelection(test, browserName, className, testMethodName, TestScript, "CPU 15 MIN AVERAGE", "critical");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 3);

	}
	
	
	@Test(priority = 4 )
	public void ValidateSummaryPanelKeyCount() {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "total");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 34);
		
	}
	
	

	@Test(priority = 5)
	public void ValidateBlackout() {
		String TestScript = "Validate Blackout";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Only Show Blackouts");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blackout", "SYSACNWINDOWS04_BLACKOUT_DAILY","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Hide Blackouts");

	}
	
	@Test(priority = 6)
	public void ValidateBlackList() {
		String TestScript = "Validate BlackList";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
	
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Only Show Blacklisted");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "SYSACNWINDOWS03_BLACKLIST","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Hide Blacklisted");

	}
	

	@Test(priority = 7 )
	public void ValidateOffline() {
		String TestScript = "Validate Offline ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "Offline");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "offline", "SYSACNLINUX01_OFFLINE","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "All");
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Hide Filters");

	}
	
	
	@Test(priority = 8 )
	public void ValidateCriticalWarningMetricValues() {
		String TestScript = "Validate  Summary Panel Critical Warning Metric Values";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.ValidateFirstPageNavigation(test, browserName, className, testMethodName, TestScript);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']//table", 5, "86.00 %", "critical", "SYSACNLINUX02",1);
		//stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, 4, "85.00 %", "warning", "SYSACNWINDOWS02");
	}
	
	@Test(priority = 9)
	public void ValidateSubPanels() {
		String TestScript = "Validate subpanels";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "CPU", 2);
		stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "Physical Disk", 6);
		stackpf.ValidateSummarySubPanels(test, browserName, className, testMethodName, TestScript, "Overall", 1);
		

	}
	
	
	@Test(priority = 10  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "SYSACNLINUX02");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "SYSACNLINUX02","//div[@id='summary_table_1']//table/tbody/tr/td");

	}
	
	@Test(priority = 11) //, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table",1, 4, "79.00 %", "success");
	}

	@Test(priority = 12)
	public void ValidatehostInformationPanel() {
		String TestScript = "Validate  host Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement hostInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement hostInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,hostInformationPanelNameElement, hostInformationPanelTableElement, "No",0,0,"","");

	}

	@Test(priority = 13)
	public void ValidateserverDetailsPanel() {
		String TestScript = "Validate serverDetails Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement serverDetailsPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_server_panel_1']/div/h2"));
		WebElement serverDetailsPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_server_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,serverDetailsPanelNameElement, serverDetailsPanelTableElement, "No",0,0,"","");
	}

	@Test(priority = 14)
	public void ValidatesystemInformationPanel() { 
		String TestScript = "Validate systemInformation Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement systemInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement systemInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,systemInformationPanelNameElement, systemInformationPanelTableElement, "No",0,0,"","");
	}

	@Test(priority = 15)
	public void ValidatereportPercentageAvailabilityPanel() {
		String TestScript = "Validate reportPercentageAvailability Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement reportPercentageAvailabilityPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']/div/h2"));
		WebElement reportPercentageAvailabilityPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,reportPercentageAvailabilityPanelNameElement,reportPercentageAvailabilityPanelTableElement, "No",0,0,"","");
	}

	@Test(priority = 16)
	public void ValidateCPUPanel() {
		String TestScript = "Validate CPU Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement cpuPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_3']/div/h2"));
		WebElement cpuPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_3']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,cpuPanelNameElement, cpuPanelTableElement,  "No",0,0,"","");	
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='key_drilldown_panel_3']//table", 3, "79.00 %", "success", "_Total",1);

	}

/*	@Test(priority = 15)
	public void ValidateloadAveragePanel() {
		String TestScript = "Validate loadAverage Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement loadAverageNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_4']/div/h2"));
		WebElement loadAverageTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_4']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,loadAverageNameElement, loadAverageTableElement, "No",0,0,"","");
		
	}
	*/

	@Test(priority = 17)
	public void ValidatememoryPanel() {
		String TestScript = "Validate memory Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement memoryNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_5']/div/h2"));
		WebElement memoryTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_5']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,memoryNameElement,memoryTableElement, "No",0,0,"","");
	}

	@Test(priority = 18)
	public void ValidatelogicalDiskPanel() {
		String TestScript = "Validate logicalDisk Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement logicalDiskNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_6']/div/h2"));
		WebElement logicalDiskTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_6']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,logicalDiskNameElement, logicalDiskTableElement, "No",0,0,"","");
	}

	@Test(priority = 19)
	public void ValidatephysicalDiskPanel() {
		String TestScript = "Validate physicalDisk Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement physicalDiskNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_7']/div/h2"));
		WebElement physicalDiskTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_7']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,physicalDiskNameElement, physicalDiskTableElement, "No",0,0,"","");
	}

	@Test(priority = 20)
	public void ValidatenetworkPanel() {
		String TestScript = "Validate network Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement networkNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_8']/div/h2"));
		WebElement networkTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_8']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,networkNameElement, networkTableElement, "No",0,0,"","");
	}


	@Test(priority = 21)
	public void ValidateBreachandAlerts() throws InterruptedException {
		String TestScript = "Validate Breach and alerts";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.clickBreachInformation(test, browserName, className, testMethodName, TestScript);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_1']//table", 4, "86.00", "critical", "SYSACNLINUX02",1);

		Thread.sleep(5000);
		stackpf.clickAlertInformation(test, browserName, className, testMethodName, TestScript);
	//	stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_2']//table", 8, "86.00", "critical", "SYSACNLINUX02",5);

	}
	
	
	@Test(priority = 22)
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