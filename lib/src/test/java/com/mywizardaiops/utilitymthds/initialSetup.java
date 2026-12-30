package com.mywizardaiops.utilitymthds;

import org.testng.annotations.AfterMethod;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Properties;

import javax.naming.ServiceUnavailableException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
//import com.codeborne.selenide.Configuration;
import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.mywizardaiops.stack.pageFactory.LoginPageFactory;
import com.mywizardaiops.stack.pageFactory.SplunkHomePageFactory;


public class initialSetup extends General_methods{
	
	ExtentReports extent;
	utilitymethods um;
	
	
	
	public initialSetup(ITestContext context, String className) {
		this.extent = ExtentTests.ExtentReporter(context,className);
	}
	
	static void cleanSWReports_Screenshots() {
		File screenshots=new File(System.getProperty("user.dir")+"/Screenshots");
        if (!screenshots.exists()) {
        	screenshots.mkdirs();  
        }
		final File[] files = screenshots.listFiles();
		for(File file :files)
			file.delete();
		
		File reports=new File(System.getProperty("user.dir")+"/CSVReport");
        if (!reports.exists()) {
        	reports.mkdirs();  
        }
		final File[] files2 = reports.listFiles();
		for(File file :files2)
			file.delete();		
		// System.out.println("static");
	}
	
	
	public Object[][] setupNew(ExtentTest test, String browserName, String AppVersion, String ApplicationName, String ReleaseMonth, String DeploymentType,
			String URL, String Username, String Password, String className, String browserNameName,ITestContext context) throws Throwable {
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
		System.out.println("setUP ---");
		Properties prop = new Properties();
		Object[][] objCSVWebDriver = new Object[1][3];
		prop=loadprop("Env.properties");
		
		//Retrieve Region details
		String Region = URL.split("/")[2];
		if(createRegionHashTable().get(Region.substring(0, 3))!=null) {
			Region = createRegionHashTable().get(Region.substring(0, 3));
		}else if(createRegionHashTable().get(Region.substring(0, 2)) != null) {
			Region = createRegionHashTable().get(Region.substring(0, 2));
		}
		
		//Setting CSV Common Fields
		CSVFileWriter CSVWriter = new CSVFileWriter();
		CSVWriter.setCommonData(ReleaseMonth,ApplicationName,AppVersion,Region,DeploymentType,URL,context);
		
		WebDriver driver = null;

		utilitymethods um = new utilitymethods();
		System.out.println("GRID set to : "+prop.getProperty("GRID"));
		//Grid Setup
		if (prop.getProperty("GRID").equalsIgnoreCase("Yes")){
			//RemoteWebDriver driver = null;
			try {
				driver = grid_setup(browserNameName);
				
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"setupNew", test,  "Grid Controller", "Grid Controller", "Launch "+browserNameName+" in Grid",
						"Chrome browserName should be successfully launched", "Chrome browserName is successfully launched using RemoteWebDriver", "Info","Yes");
				driver.manage().window().maximize(); // Always maximize firefox on windows
				driver.get(URL);
				um.getScreenshots(driver, browserNameName, className, "setupNew", "setupNew",test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"setupNew", test,"Grid Controller", "Grid Controller", "Launch URL", "URL should be launched.", " URL is launched.", "Pass","Yes");
			}catch (Exception e) {
				System.out.println("GridLoginError");
				e.printStackTrace();
				um.getScreenshots(driver, browserNameName, className, "setupNew", "setupNew",test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"setupNew", test, "Grid Controller", "Grid Controller", "Launch URL", "URL should be launched.", " URL is not launched.", "Fail","Yes");
				tearDown(test, driver, CSVWriter, URL, URL, ApplicationName, DeploymentType, className);
			}
			
		}
		else {
		// For driver instance

			try {
				driver=launchbrowserName(test, URL, CSVWriter, browserNameName, className, testMethodName);
				driver.manage().window().maximize();
				um.getScreenshots(driver, browserNameName, className, testMethodName, "setupNew",test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"setupNew", test,"Launch URL", "Launch URL", "Launch URL", "URL should be launched.", "URL is  launched.", "Pass","No");

			}catch (Exception e) {
				e.printStackTrace();
				um.getScreenshots(driver, browserNameName, className, testMethodName, "setupNew",test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"setupNew", test,"Launch URL", "Launch URL", "Launch URL", "URL should be launched.", "URL is not launched.", "Fail","Yes");
				tearDown(test, driver, CSVWriter, URL, URL, ApplicationName, DeploymentType, className);
			}
		}
		
		try {
			if(driver.getTitle().equalsIgnoreCase("503 Service Unavailable")){
				um.getScreenshots(driver, browserNameName, className, testMethodName, "setupNew",test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"setupNew", test, "Launch URL", "Launch URL", "Launch URL", "URL should be launched.", driver.getTitle(), "Fail","Yes");
				tearDown(test, driver, CSVWriter, URL, ApplicationName, DeploymentType, className,browserNameName);
				throw new ServiceUnavailableException();
			}
		}catch (Exception e) {
			e.printStackTrace();
			um.getScreenshots(driver, browserNameName, className, testMethodName, "setupNewError",test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"setupNewError", test, "Launch URL", "Launch URL", "Launch URL","URL should be launched.", "URL is not launched.", "Fail","Yes");

			//All good. URL is working
			
		}
		
		//implicitlyWait
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
		
		
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		
		
		//Login Code
		LoginPageFactory login=new LoginPageFactory(driver, CSVWriter);
		System.out.println(Username+" password: ");
		login.login(test,browserName,className, Username, Password);
		
		//um.getScreenshots(driver, browserNameName, className, "setupNew", "Login",test);
    	
		/*
		 * //Clicking App try { SplunkHomePageFactory splunk=new
		 * SplunkHomePageFactory(driver, CSVWriter);
		 * splunk.clickApp(test,browserName,className, DeploymentType, ApplicationName);
		 * }catch (Exception e) { e.printStackTrace();
		 * CSVWriter.regressionWriteCsvList(test, "Click on Search and Reporting",
		 * "Click on Search and Reporting", "Click on Search and Reporting",
		 * "Search and Reporting should be clicked.",
		 * "Search and Reporting  is not clicked.","Fail"); tearDown(test, driver,
		 * CSVWriter, URL, ApplicationName, DeploymentType, className,browserNameName);
		 * 
		 * throw e; }
		 */	
    	//Passing CSVWriter and driver through Object Type Array
    	objCSVWebDriver[0][0]=driver;
    	objCSVWebDriver[0][1]=CSVWriter;
		
		
		return objCSVWebDriver;
	}
	
	@AfterMethod
	public void tearDown(ExtentTest test, WebDriver driver,CSVFileWriter CSVWriter, String URL, String ApplicationName,String DeploymentType, String className, String browserNameName){
		
		//Retrieve Region details
		String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();

//		// System.out.println(URL);
		String Region = URL.split("/")[2];
		if(createRegionHashTable().get(Region.substring(0, 3))!=null) {
			Region = createRegionHashTable().get(Region.substring(0, 3));
		}else if(createRegionHashTable().get(Region.substring(0, 2)) != null) {
			Region = createRegionHashTable().get(Region.substring(0, 2));
		}
				
		String InstanceName = URL.split("/")[2];
		try{
			driver.quit();
			//CSVWriter.regressionWriteCsvList( test, "browserName quit error","browserName quit error", "Quit Chrome browserName", "browserName should be quitted", browserNameName+" browserName is quitted", "Info");
  
			// um.getScreenshots(driver, browserNameName, className, testMethodName, "tearDown",test);
			//CSVWriter.ExtentReporting(browserNameName, className, testMethodName,"tearDown", test, "Quit browserName","Quit browserName", "Quit Chrome browserName", "Chrome browserName should be quitted", browserNameName+" browserName is quit", "Info");
		}catch(Exception e) {
//			e.printStackTrace();
			//  um.getScreenshots(driver, browserNameName, className, testMethodName, "tearDown",test);
			//CSVWriter.regressionWriteCsvList( test, "browserName quit error","browserName quit error", "Quit Chrome browserName", "browserName should be quitted", browserNameName+" browserName is not quitted", "Fail");
		}
		finally{
			String ReportPath = System.getProperty("user.dir")+"/CSVReport";
//	        File file1 = new File(ReportPath);
//	        if (!file1.exists()) {
//	        	file1.mkdirs();  
//	        }
	           
	        Date date = new Date();
	        SimpleDateFormat simpledateformat = new SimpleDateFormat("MM_dd_yyyy_HH_mm_ss");
			String fileName = ReportPath+"/"+DeploymentType+"_"+InstanceName+"_"+Region+"_"+className+"_"+browserNameName+".csv";
			
			File reports=new File(System.getProperty("user.dir")+"/CSVReport");
	        if (!reports.exists()) {
	        	reports.mkdirs();  
	        }
			final File[] files2 = reports.listFiles();
			for(File file :files2) {
				if(file.getName().contains(Region+"_"+DeploymentType+"_"+InstanceName+"_"+className+"_"+browserNameName)) {
					file.delete();	
				}
			}
			
			CSVWriter.writeCsvFile(fileName);
			
			ExtentTests.flushExtentReports();
		}
	  }
	
	public void clearScreenshots() {
		String ScreenshotsPath = System.getProperty("user.dir")+"/Screenshots";
           
        Date date = new Date();
        SimpleDateFormat simpledateformat = new SimpleDateFormat("MM_dd_yyyy_HH_mm_ss");
//		String fileName = ReportPath+"/"+DeploymentType+"_"+InstanceName+"_"+Region+"_"+className+"_"+browserNameName+".csv";
		
		File Screenshots=new File(System.getProperty("user.dir")+"/Screenshots");
		final File[] files = Screenshots.listFiles();
		for(File file :files) {
				file.delete();	
		}
		
	}
	//Setting Up Grid.
	public static RemoteWebDriver grid_setup(String browserNameName) throws MalformedURLException{
		RemoteWebDriver RemoteWebDriver = null;
		DesiredCapabilities capabilities =new DesiredCapabilities();
		if(browserNameName.equalsIgnoreCase("firefox")) {
			//Selenium
			//capabilities.setBrowserName("firefox");
			//capabilities.setVersion("ANY");
			//Selenoid
			capabilities.setCapability("browserName", "firefox");
			capabilities.setCapability("browserVersion", "118.0");
			//capabilities.setCapability("enableVNC",true);
		}else {
			//Selenium
			//capabilities.setBrowserName("chrome");
			//capabilities.setVersion("ANY");
			 //Selenoid
			capabilities.setCapability("browserName", "chrome");
			capabilities.setCapability("browserVersion", "124.0");
			ChromeOptions options = new ChromeOptions();
	        options.setExperimentalOption("excludeSwitches",Arrays.asList("disable-popup-blocking"));
	        capabilities.setCapability(ChromeOptions.CAPABILITY, options);
			//capabilities.setCapability("enableVNC",true);

	
//			ChromeOptions options = new ChromeOptions();
//	        options.addArguments("headless");
		}												  
			//RemoteWebDriver = new RemoteWebDriver(new URL("http://10.1.44.155:4444/wd/hub"),capabilities);

			RemoteWebDriver = new RemoteWebDriver( new URL("http://0.0.0.0:4444/wd/hub"), capabilities);
			
//			RemoteWebDriver = new RemoteWebDriver(new URL("http://192.168.1.6:4444/wd/hub"),capabilities);



			return RemoteWebDriver;
		
		//return new RemoteWebDriver(new URL("https://dev-ecsdemo.mywizard360.com/wd/hub"),capabilities);
		
	}
	
}
