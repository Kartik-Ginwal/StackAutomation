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

public class SST360MonitoringClusterOverview {
	
	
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
	public SST360MonitoringClusterOverview(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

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
		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript,"UX", "UX CLUSTER",  "SST360 - Monitoring Cluster Overview");

	}
	
	@Test(priority = 1  )
	public void ValidateHeaderInfoCount() {
		String TestScript = "Validate Key count under Header";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		stackpf.HeaderInfoValidation(test, browserName, className, testMethodName, TestScript, "3", "2", "1");


		
	}
	@Test(priority = 2  )
	public void ValidateOverviewStatusVolume() {
		String TestScript = "Validate Overview Status Volume";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		WebElement successIconButton = null;

		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Success", 2);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Maintenance", 0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Warning",0);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Critical", 1);
		stackpf.moduleDataDisplayCheck(test, browserName, className, testMethodName, TestScript, "Total", 3);
		//stackpf.clickAnyIconElement(test, browserName, className, testMethodName, TestScript,successIconButton);
		
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "success");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 2);

		
	}

	@Test(priority = 3  )
	public void ValidateBarGraphStatus() {
		String TestScript = "Validate Graph status";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "CLUSTER HEALTH");

		stackpf.barChartDisplayCheck(test, browserName, className, testMethodName, TestScript, "CLUSTER STATE");

	
	
		stackpf.barChartDisplayElementSelection(test, browserName, className, testMethodName, TestScript, "CLUSTER HEALTH", "success");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 2);
		stackpf.ValidateReloadReset(test, testMethodName, testMethodName, testMethodName, TestScript, "Reset");
		
	}
	
	
	@Test(priority = 4, enabled=false )
	public void ValidateSummaryPanelKeyCount() {
		String TestScript = "Validate Count of Keys in Summary Panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.ValidateReloadReset(test, testMethodName, testMethodName, testMethodName, TestScript, "Reset");
		stackpf.OverviewStatusVolElementSelection(test, browserName, className, testMethodName, TestScript, "total");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 3);
		
	}
	
	

	@Test(priority = 4  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate selecting key from show filters and key in Summary panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		stackpf.SelectShowFilters(test, browserName, className, testMethodName, TestScript, "Show Filters");
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "TENANT01 ALL SERVER GROUP");
	//	stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='key_filter_input']", "SelectKey", "TENANT01 ALL SERVER GROUP UNAVAILABLE");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "TENANT01 ALL SERVER GROUP","//div[@id='summary_table_1']//table/tbody/tr[1]/td");

	}
	
	@Test(priority = 5)
	public void ValidateSummaryPanel() {
		String TestScript = "Validate  Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,summaryPanelNameElement, summaryPanelTableElement,"//div[@id='summary_table_1']//table",1, 2,"87.50 %","success");
	}

	@Test(priority = 6)
	public void ValidateClusterInformationPanel() {
		String TestScript = "Validate  Cluster Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement clusterInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']/div/h2"));
		WebElement clusterInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,clusterInformationPanelNameElement, clusterInformationPanelTableElement, "No",0,0,"","");

	}

	@Test(priority = 7)
	public void ValidateOverALLPanel() {
		String TestScript = "Validate OverALL Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement OverALLPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']/div/h2"));
		WebElement OverALLPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,OverALLPanelNameElement, OverALLPanelTableElement, "No",0,0,"","");
	}

	

	@Test(priority = 8)
	public void ValidatereportPercentageAvailabilityPanel() {
		String TestScript = "Validate reportPercentageAvailability Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement reportPercentageAvailabilityPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']/div/h2"));
		WebElement reportPercentageAvailabilityPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_2']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,reportPercentageAvailabilityPanelNameElement,reportPercentageAvailabilityPanelTableElement, "No",0,0,"","");
	}

	@Test(priority = 9)
	public void ValidateImpactedUIDPanel() {
		String TestScript = "Validate ImpactedUID Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement ImpactedUIDPanelNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_cluster_1']/div/h2"));
		WebElement ImpactedUIDPanelTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_cluster_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,ImpactedUIDPanelNameElement, ImpactedUIDPanelTableElement, "No",0,0,"","");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='key_drilldown_panel_cluster_1']", 1);
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Validation", "DEFAULT_HOST : DEMO_SYSACN_OFFLINEHOST","//div[@id='key_drilldown_panel_cluster_1']//table/tbody/tr/td");


	}

	@Test(priority = 10)
	public void ValidateCountOfKeysPanel() {
		String TestScript = "Validate Count Of Healthy keys over Total keys Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement CountOfHostsNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_cluster_2']/div/h2"));
		WebElement CountOfHostsTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_cluster_2']//div[@class='panel-element-row']"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,CountOfHostsNameElement, CountOfHostsTableElement, "No",0,0,"","");
		
	}

	@Test(priority = 11)
	public void ValidateAffliatedHostsPanel() {
		String TestScript = "Validate AffliatedHosts Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement AffliatedHostsNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_cluster_3']/div/h2"));
		WebElement AffliatedHostsTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_cluster_3']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,AffliatedHostsNameElement,AffliatedHostsTableElement, "No",0,0,"","");
		stackpf.ValidateSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='key_drilldown_panel_cluster_3']", 9);
		stackpf.SelectKeyValidation(test, browserName, className, testMethodName, TestScript,"//div[@id='affiliated_host_filter_input']", "SelectKey", "DEFAULT_HOST : DEMO_ORACLE_CLOUD_OAC");
		stackpf.FilterValueValidation(test, browserName, className, testMethodName, TestScript, "Key Selection", "DEFAULT_HOST : DEMO_ORACLE_CLOUD_OAC","//div[@id='key_drilldown_panel_cluster_3']//table/tbody/tr/td");


	}
	
	
	@Test(priority = 12, dependsOnMethods = "ValidateAffliatedHostsPanel")
	public void ValidateAffliatedHostsSummaryPanel() {
		String TestScript = "Validate Affliated Hosts Summary Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		//WebElement summaryPanelNameElement = driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2"));
		//WebElement summaryPanelTableElement = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		WebElement AffliatedHostsNameElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_cluster_3']/div/h2"));
		WebElement AffliatedHostsTableElement = driver.findElement(By.xpath("//div[@id='key_drilldown_panel_cluster_3']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,AffliatedHostsNameElement, AffliatedHostsTableElement,"//div[@id='key_drilldown_panel_cluster_3']//table",1, 3, "Online", "success");
	}
	
	@Test(priority = 13)
	public void ValidateTransactionInformationPanel() {
		String TestScript = "Validate Transaction Information Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement hostInformationPanelNameElement = driver.findElement(By.xpath("//div[@id='key_information_panel_2']/div/h2"));
		WebElement hostInformationPanelTableElement = driver.findElement(By.xpath("//div[@id='key_information_panel_2']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,hostInformationPanelNameElement, hostInformationPanelTableElement, "No",0,0, "","");

	}
	
	@Test(priority = 14)
	public void ValidatedrilldownOverAllPanel() {
		String TestScript = "Validate drilldown Overall Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement serverDetailsPanelNameElement = driver.findElement(By.xpath("//div[@id='sub_drilldown_panel_1']/div/h2"));
		WebElement serverDetailsPanelTableElement = driver.findElement(By.xpath("//div[@id='sub_drilldown_panel_1']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,serverDetailsPanelNameElement, serverDetailsPanelTableElement, "No",0,0, "","");
	}

	@Test(priority = 15)
	public void ValidateDrilldown24hrAvailabilityPanel() {
		String TestScript = "Validate Report - 24hour % Availability Drilldown Panel";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		WebElement GeneralPanelNameElement = driver.findElement(By.xpath("//div[@id='sub_drilldown_panel_2']/div/h2"));
		WebElement GeneralPanelTableElement = driver.findElement(By.xpath("//div[@id='sub_drilldown_panel_2']//table"));
		stackpf.panelToValidate(test, browserName, className, testMethodName, TestScript,GeneralPanelNameElement, GeneralPanelTableElement, "No",0,0, "","");
	}

	
	@Test(priority = 16)
	public void ValidateBreachandAlerts() throws InterruptedException {
		String TestScript = "Validate Breach and alerts";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		Thread.sleep(5000);
		stackpf.clickBreachInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
	//	stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_1']//table", 4, "0.00", "critical", "TENANT01 ALL SERVER GROUP UNAVAILABLE",1);
		
		stackpf.clickAlertInformation(test, browserName, className, testMethodName, TestScript);
		Thread.sleep(2000);
	//	stackpf.KeyValueToValidate(test, browserName, className, testMethodName, TestScript,"//div[@id = 'alert_table_2']//table", 8, "0.00", "critical", "TENANT01 ALL SERVER GROUP UNAVAILABLE",5);
	
	}
	@Test(priority = 19)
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
