package com.mywizardaiops.stack.test;

import java.util.ArrayList;

import org.openqa.selenium.WebDriver;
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

public class HostService360HealthCheck {
	
	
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
	public HostService360HealthCheck(String SplunkVersion, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType, String URL, String AdminUsername, String Password, String UserUsername, String UserPassword) {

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
		
		stackpf.NavigatetoDashboard(test, browserName, className, testMethodName, TestScript,"PROCESS", "Health Check",  "HOST SERVICE360 Health Check");

	}
	@Test(priority = 1  )
	public void ValidateKeySelectionSummaryPanel() {
		String TestScript = "Validate Start, Reset and Export button on top of panel ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		stackpf.ValidateStartResetExport(test, browserName, className, testMethodName, TestScript, "Start");
		stackpf.ValidateStartResetExport(test, browserName, className, testMethodName, TestScript, "Reset");
		stackpf.ValidateStartResetExport(test, browserName, className, testMethodName, TestScript, "Export Results");
		

	}
	
	
	@Test(priority = 2 )
	public void ValidateTopModuleData() {
		String TestScript = "Validate Overview Status Volume ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		try {
			Thread.sleep(30000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} 
		//WebElement successIconButton = null;

		stackpf.validateHealthCheckmoduleData(test, browserName, className, testMethodName, TestScript, "TOTAL",6);

		stackpf.validateHealthCheckmoduleData(test, browserName, className, testMethodName, TestScript, "SUCCESS",5);

		stackpf.validateHealthCheckmoduleData(test, browserName, className, testMethodName, TestScript, "MAINTENANCE",0);

		stackpf.validateHealthCheckmoduleData(test, browserName, className, testMethodName, TestScript, "WARNING",0);

		stackpf.validateHealthCheckmoduleData(test, browserName, className, testMethodName, TestScript, "CRITICAL",1);
		
		
	}
	
	
	
	@Test(priority = 3  )
	public void ValidateSummaryPanelKeyCount() throws InterruptedException {
		String TestScript = "Validate Host in Summary panel and Drilldown and side panels ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		
		stackpf.ValidateHealthCheckSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 6);
		stackpf.ValidateHealthCheckDrilldownpanels(test, browserName, className, testMethodName, TestScript, "Data Collector Error Count", "success","Splunk Environment","_Total");
		//stackpf.ValidateHealthCheckDrilldownpanels(test, browserName, className, testMethodName, TestScript, "Data Collector Error Count", "critical","I-0981B5DB78864E487",	"Metric Label	Metric Value	Additional Info I-0981B5DB78864E487	ExecProcessor");
		stackpf.ValidateHealthCheckDrilldownpanels(test, browserName, className, testMethodName, TestScript, "Host Service360 Tier3 CI Count", "success","TENANT01","acn_hostservice360_tenant01_tier3_idx");
		//stackpf.ValidateHealthCheckDrilldownpanels(test, browserName, className, testMethodName, TestScript, "Infra360 Host Detailed Linux Tier3 CI Count", "success","TENANT01","acn_infra360host-detailed-linux_tenant01_tier3_idx","7 Count");
		//stackpf.ValidateHealthCheckDrilldownpanels(test, browserName, className, testMethodName, TestScript, "Infra360 Host Detailed Linux Tier3 Indexing Delay", "success","TENANT01","acn_infra360host-detailed-linux_tenant01_tier3_idx","6.00 secs");
		//stackpf.ValidateHealthCheckDrilldownpanels(test, browserName, className, testMethodName, TestScript, "Infra360 Host Detailed Linux Tier3 UID Count", "success","TENANT01","acn_infra360host-detailed-linux_tenant01_tier3_idx","85 Count");
		//stackpf.ValidateHealthCheckDrilldownpanels(test, browserName, className, testMethodName, TestScript, "Sudo Error Count", "success","Splunk Environment","_Total","0 Count");
		
		
	}
	
	@Test(priority = 4  )
	public void ValidatePaneResetFunctionality() throws InterruptedException {
		String TestScript = "Validate whole panel reset ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
		
		//stackpf.ValidateHealthCheckSummaryPanelKeyCount(test, browserName, className, testMethodName, TestScript, "//div[@id='summary_table_1']", 6);
		stackpf.ValidateHealthCheckPanelsReset(test, browserName, className, testMethodName, TestScript);
		stackpf.validateHealthCheckmoduleData(test, browserName, className, testMethodName, TestScript, "TOTAL",0);
		
	}
	
	
	@Test(priority = 5)
	public void ValidateCopyRight() throws InterruptedException {
		String TestScript = "Validate copyright ";
		ExtentTest test = test1.createNode(TestScript);
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		
		//Ranjith
		System.out.println("**************** "+testMethodName+" ****************");
		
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
