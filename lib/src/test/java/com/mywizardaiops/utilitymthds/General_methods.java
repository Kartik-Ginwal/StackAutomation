package com.mywizardaiops.utilitymthds;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import com.aventstack.extentreports.ExtentTest;
import  com.mywizardaiops.utilitymthds.utilitymethods;

public class General_methods {

	//Launches chrome browserName
	public WebDriver launchbrowserName(ExtentTest test, String url, CSVFileWriter CSVWriter, String browserName, String className, String testMethodName) {
		WebDriver driver = null;
		utilitymethods um;
		String pageTitle ="";
		 um = new utilitymethods();
		Properties prop = new Properties();
		 InputStream input = null;
		try {
			input = new FileInputStream("Env.properties");
		} catch (FileNotFoundException e) {
			//e.printStackTrace();
		}
	    try {
			prop.load(input);
		} catch (IOException e1) {
			e1.printStackTrace();
		}
    	try{
    		if (browserName.equalsIgnoreCase("chrome")){
    		pageTitle="Launch Chrome browserName";
    		ChromeOptions options = new ChromeOptions();
    		//options.addArguments("--headless=new");
	       
			if (prop.getProperty("PLATFORM").contains("win")) {
				System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"/drivers/chromedriver.exe");
				// System.setProperty("webdriver.http.factory", "jdk-http-client");
				
				}
	    	else if (prop.getProperty("PLATFORM").contains("LINUX")) {
				System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"/drivers/LINUX/chromedriver");
	    	}
	    	else if (prop.getProperty("PLATFORM").contains("mac")) {
				System.setProperty("webdriver.chrome.driver", System.getProperty("user.dir")+"/drivers/chromedriver");
	    	}

	        driver = new ChromeDriver(options);
	        DesiredCapabilities caps = new DesiredCapabilities();
	        options.setExperimentalOption("excludeSwitches",Arrays.asList("disable-popup-blocking"));
	        caps.setCapability(ChromeOptions.CAPABILITY, options);
	        driver.get(url);
	        um.getScreenshots(driver, browserName, className, "setupNew", "launchbrowserName",test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"launchbrowserName", test,  pageTitle,pageTitle, "Launch "+browserName, browserName+" browserName should be successfully launched", browserName+ " is successfully launched", "Info","No");
			

	    	} else if (browserName.equalsIgnoreCase("firefox")) {
	
		    		FirefoxOptions options = new FirefoxOptions();
		
		    		
		    		if (prop.getProperty("PLATFORM").contains("win")) {
		        		System.setProperty("webdriver.gecko.driver", System.getProperty("user.dir") + "/drivers/geckodriver.exe");
		    			
			    	}
			    	else if (prop.getProperty("PLATFORM").contains("mac")) {
			    		System.setProperty("webdriver.gecko.driver", System.getProperty("user.dir") + "/drivers/geckodriver");
			    		
			    		options.setBinary("/Applications/Firefox.app/Contents/MacOS/firefox-bin");
			    	}
		    		
		    		driver = new FirefoxDriver(options);
		    		  DesiredCapabilities caps = new DesiredCapabilities();
		  	        caps.setCapability(ChromeOptions.CAPABILITY, options);
					driver.get(url);
					um.getScreenshots(driver, browserName, className, "setupNew", "launchbrowserName",test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,"launchbrowserName", test, pageTitle, pageTitle, "Launch Firefox", "FireFox browserName should be successfully launched","FireFox browserName is successfully launched", "Info","No");
	    	} 
	    	else if (browserName.equalsIgnoreCase("IE")) {
	
				System.setProperty("webdriver.ie.driver", System.getProperty("user.dir") + "/drivers/IEDriverServer");
				driver = new InternetExplorerDriver();
				driver.get(url);
				um.getScreenshots(driver, browserName, className, "setupNew", "launchbrowserName",test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"launchbrowserName", test,  pageTitle, pageTitle,"Launch IE",  "IE browserName should be successfully launched", "IE browserName is successfully launched", "Info","No");
	    	}
    	}catch(Exception e){
    		//um.getScreenshots(driver, browserName, className, "setupNew", "launchbrowserName",test);
    		CSVWriter.ExtentReporting(browserName, className, testMethodName,"launchbrowserName", test,  pageTitle,pageTitle, "Launch "+browserName, browserName+" browserName should be successfully launched", browserName+" browserName is not launched", "Fail","Yes");
    		//e.printStackTrace();
    		throw e;
    	}
        return driver;
	}
	
	public static Properties loadprop(String filename){
		 File file = new File(filename);
		  
			FileInputStream fileInput = null;
			try {
				fileInput = new FileInputStream(file);
			} catch (FileNotFoundException e) {
				//e.printStackTrace();
			}
			Properties prop = new Properties();
			
			//load properties file
			try {
				prop.load(fileInput);
			} catch (IOException e) {
				//e.printStackTrace();
			}
			return prop;
			
	}
	
	public Hashtable<String, String> createRegionHashTable() {
		Hashtable<String, String> hashtable = new Hashtable<String, String>();
		   
		// Adding Key and Value pairs to Hashtable
		   hashtable.put("dh","Sydney");
		   hashtable.put("dh1","Virginia");
		   hashtable.put("dh2","Frankfurt");
		   hashtable.put("dh3","Singapore");
		   hashtable.put("dh4","Tokyo");
		   hashtable.put("dh5","Ireland");
		   return hashtable;
	}
	
	public static String getPassword() {
		String Password="";
		try {
		if(loadprop("Env.properties").getProperty("GRID").equalsIgnoreCase("No"))
		Password = loadprop("Env.properties").getProperty("Password");
		else
		Password = System.getenv("test_password");
		}catch(Exception e) {
		e.printStackTrace();
		}
		return Password;
		}
}
