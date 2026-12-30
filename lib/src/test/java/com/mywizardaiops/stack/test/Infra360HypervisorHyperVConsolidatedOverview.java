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



public class Infra360HypervisorHyperVConsolidatedOverview {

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
	public Infra360HypervisorHyperVConsolidatedOverview(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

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

	//	splunk.clickApp(test, browserName,className, DeploymentType, "GenWizard Stack Monitoring Suite", "Stack Homepage | GenWizard");

	}


	@Test(priority = 0)
	public void NavigatetoDashboard  () {
		String TestScript = "Validate  Navigating to Dashboard";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.NavigatetoSubDashboard(test, browserName, className, testMethodName, TestScript,"INFRA", "INFRA360 Hypervisor", "Hyper-V", "INFRA360 HYPERVISOR Hyper-V Consolidated Overview");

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
		stackpf.HeaderInfoValidationHyperV(test, browserName, className, testMethodName, TestScript, "8", "7", "1", "2","2","0");


		
	}
	@Test(priority = 2  )
	public void ValidateOverviewStatusVolume() {
		String TestScript = "Validate Overview Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		WebElement OverviewVolumeButton = null;

		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success", 2);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Maintenance", 2);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Warning",1);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Critical", 2);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total", 7);
	//	stackpf.clickAnyIconElement(test, browserName, className, testMethodName, TestScript,OverviewVolumeButton);
		
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "warning");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);

		
	}

	@Test(priority = 3  )
	public void ValidateBarGraphStatus() {
		String TestScript = "Validate Graph status";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "HOST HEALTH");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "NODE HEALTH");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "VM STATUS");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "DISK");
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "NETWORK STATUS");

		stackpf.barChartDisplayElementSelection(test, browserName, className, testMethodName, TestScript,  "DISK", "warning");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.ValidateReloadReset(test, testMethodName, testMethodName, testMethodName, TestScript, "Reset");
	}
	
	
	@Test(priority = 4 )
	public void ValidateSummaryPanelKeyCount() {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "total");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 7);
		
	}
	
	

	@Test(priority = 5)
	public void ValidateBlackout() {
		String TestScript = "Validate Blackout";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Only Show Blackouts");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blackout", "CLUSTER1_BLACKOUT_DAILY","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blackout", "Hide Blackouts");

	}
	
	@Test(priority = 6)
	public void ValidateBlackList() {
		String TestScript = "Validate BlackList";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
	
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Only Show Blacklisted");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "CLUSTER1_BLACKLIST","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "blacklist", "Hide Blacklisted");

	}
	

	@Test(priority = 7)
	public void ValidateOffline() {
		String TestScript = "Validate Offline ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "Offline");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Offline", "CLUSTER_OFFLINE_HOST","//div[@id='summary_table_1']//table/tbody/tr/td");
		stackpf.SelectFilterValidation(test, browserName, className, testMethodName, TestScript, "online", "All");
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Hide Filters");

	}
	
	
	@Test(priority = 8)
	public void ValidateCriticalWarningMetricValues() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//stackpf.ValidateFirstPageNavigation(test, browserName, className, testMethodName, TestScript);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id='summary_table_1']", 6, "19.00 % (c14f01e8-b3a0-4707-a7e7-dd9c0d796592)", "warning", "CLUSTER1",1);
	}
	
	@Test(priority = 9  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "NON CLUSTERED");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "NON CLUSTERED","//div[@id='summary_table_1']//table/tbody/tr/td");

	}
	
	@Test(priority = 10)//, dependsOnMethods = "ValidateKeySelectionSummaryPanel")
	public void ValidateSummaryPanel() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table",1, 4, "Available (QLOHYPP1)", "success");
	}

	
	
	@Test(priority = 11)
	public void ValidateNodeInformationPanel() {
		String TestScript = "Validate  NODE INFORMATION Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ClusterInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement ClusterInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ClusterInformationPanelNameElement, ClusterInformationPanelTableElement, "No",0,0,"","");
		}



	@Test(priority = 12)
	public void ValidateNodeStatePanel() {
		String TestScript = "Validate NODE STATE Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement CLUSTERSTATEPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement CLUSTERSTATEPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,CLUSTERSTATEPanelNameElement, CLUSTERSTATEPanelTableElement, "No",0,0,"","");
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
	public void ValidateNodeOverviewPanel() {
		String TestScript = "Validate NODE OVERVIEW Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement NodeOverviewPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_3']/div/h2"));
		WebElement NodeOverviewPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_3']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,NodeOverviewPanelNameElement, NodeOverviewPanelTableElement, "No",0,0,"","");	
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, "//div[@id='key_drilldown_panel_3']//table", 2, "Available", "success", "QLOHYPP1", 1);
		stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript, "//div[@id='key_drilldown_panel_3']//table", 2, "Available", "success", "VIOHYPP1", 1);

	}

	@Test(priority = 15)
	public void ValidateVMOverviewPanel() {
		String TestScript = "Validate VM OVERVIEW Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement VMOverviewPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_4']/div/h2"));
		WebElement VMOverviewPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_4']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,VMOverviewPanelNameElement, VMOverviewPanelTableElement, "No",0,0,"","");	
	
	}

	@Test(priority = 16 , enabled = false) //only for clustered ones
	public void ValidateCLUSTERNETWORKOVERVIEWPanel() {
		String TestScript = "Validate CLUSTER NETWORK OVERVIEW Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement CLUSTERNETWORKOVERVIEWPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_5']/div/h2"));
		WebElement CLUSTERNETWORKOVERVIEWPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_5']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,CLUSTERNETWORKOVERVIEWPanelNameElement, CLUSTERNETWORKOVERVIEWPanelTableElement, "No",0,0,"","");	
	}

	@Test(priority = 17 , enabled = false)
	public void ValidateClusterVolDiskOverviewPanel() {
		String TestScript = "Validate CLUSTER VOLUME DISK OVERVIEW Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ClusterVolDiskOverviewPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_6']/div/h2"));
		WebElement ClusterVolDiskOverviewPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_6']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ClusterVolDiskOverviewPanelNameElement, ClusterVolDiskOverviewPanelTableElement, "No",0,0,"","");	
	}

	@Test(priority = 18)
	public void ValidatePhysicalDiskOverviewPanel() {
		String TestScript = "Validate PHYSICAL DISK OVERVIEW Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement PhysicalDiskOverviewPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_7']/div/h2"));
		WebElement PhysicalDiskOverviewPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_7']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,PhysicalDiskOverviewPanelNameElement, PhysicalDiskOverviewPanelTableElement, "No",0,0,"","");	
	}

	
	
	@Test(priority = 19)
	public void ValidateBreachandAlerts() throws InterruptedException {
		String TestScript = "Validate Breach and alerts";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.clickBreachInformation(test, browserName, className, testMethodName, TestScript);
		//stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_1']//table", 4, "0", "critical", "NON CLUSTERED",1);

		Thread.sleep(5000);
		stackpf.clickAlertInformation(test, browserName, className, testMethodName, TestScript);
		//stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_2']//table", 8, "1", "critical", "CLUSTER1",5);

	}
	@Test(priority = 20)
	public void ValidateCopyRight() throws InterruptedException {
		String TestScript = "Validate copyright";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		stackpf.ValidateCopyRight(test, browserName, className, testMethodName, TestScript,"2001-2024 Accenture. All Rights Reserved. Powered By Accenture.");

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