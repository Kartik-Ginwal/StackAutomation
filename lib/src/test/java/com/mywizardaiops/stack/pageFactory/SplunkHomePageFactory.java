package com.mywizardaiops.stack.pageFactory;

import java.time.Duration;
import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.mywizardaiops.utilitymthds.CSVFileWriter;
import com.mywizardaiops.utilitymthds.ExtentTests;
import com.mywizardaiops.utilitymthds.stackCommonMethods;

public class SplunkHomePageFactory extends stackCommonMethods{

	WebDriver driver;
	String pageTitle;
	CSVFileWriter CSVWriter;
	ExtentReports extent;
	
public SplunkHomePageFactory(WebDriver driver, CSVFileWriter CSVWriter) {
	this.driver=driver;
	this.CSVWriter = CSVWriter;
	this.extent = ExtentTests.extent;
	PageFactory.initElements(driver, this);
}
/**
 * All WebElements are identified by @FindBy annotation
 */


	
	
	@FindBy(xpath = "//div[text()='Search & Reporting']")
	WebElement SearchandReport;
	
	public WebDriver clickApp(ExtentTest test, String browserName, String className, String DeploymentType, String ApplicationName, String DashboardTitle) throws Exception{
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofMinutes(1));
        String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
        getScreenshots(driver, browserName, className, testMethodName, "Click on Stack",test);
		try {
			try {
				System.out.println("Title "+driver.getTitle());
				wait.until(ExpectedConditions.titleContains("Home"));
				driver.getTitle().contains("Home");
			}catch(Exception e) {
				e.printStackTrace();
			}
			
			WebElement App = driver.findElement(By.xpath("(//span[text()='"+ApplicationName+"'])[2]"));
		//	WebElement App = driver.findElement(By.xpath("//div[text()='"+ApplicationName+"']"));
			wait.until(ExpectedConditions.visibilityOf(App));
			if(App.isDisplayed()) {
				String AppName= App.getText();
				App.click();
				try {
					wait = new WebDriverWait(driver, Duration.ofSeconds(20));
					System.out.println(driver.getTitle());
					if(driver.getTitle().contains(DashboardTitle)){
						 getScreenshots(driver, browserName, className, testMethodName, "clickApp",test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"Splunk Homepage", "Splunk Homepage", "Click on "+AppName+" App", AppName+" App should be clickable.", DashboardTitle+" - App is displayed and clicked", "Pass","Yes");
					
					}
					}catch(Exception e) {
						 getScreenshots(driver, browserName, className, testMethodName, "clickApp",test);
							CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"Splunk Homepage", "Splunk Homepage", "Click on "+AppName+" App", AppName+" App should be clickable.", AppName+" - App is not displayed and clicked", "Fail","Yes");
						
					}
			}else {
				 getScreenshots(driver, browserName, className, testMethodName, "clickAppFail",test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickAppFail",test,"Splunk Homepage", "Splunk Homepage","Click on "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" is not displayed and not clicked", "Fail","Yes");
			}
		
		}catch (NoSuchElementException e) {
			e.printStackTrace();
			 getScreenshots(driver, browserName, className, testMethodName, "clickApp"+ApplicationName,test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp"+ApplicationName,test,"Splunk Home Page", "Splunk Home Page","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
			
			throw e;
		}catch (NullPointerException e) {
			e.printStackTrace();
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"Splunk Home Page", "Splunk Home Page","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
			getScreenshots(driver, browserName, className, testMethodName,  "clickApp",test);
			
			throw e;
		}catch (Exception e) {
			e.printStackTrace();
			 getScreenshots(driver, browserName, className, testMethodName, "clickApp",test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"Splunk Home Page", "Splunk Home Page","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
			
			
			throw e;
		}
		return driver;			
		
	}
	
	/*
	sleep(5000);
	Set<String> windows2 = driver.getWindowHandles();
	Iterator<String> Iterator2 = windows2.iterator();
	//String parentid = Iterator2.next();
	String childid  = Iterator2.next();
	driver.switchTo().window(childid); */


	
	
	
	
public WebDriver clickLaunchPadApp(ExtentTest test, String browserName, String className, String DeploymentType, String ApplicationName, String DashboardName) throws Exception{
	Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofMinutes(1));
    String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
    getScreenshots(driver, browserName, className, testMethodName, "Click on Stack",test);
	try {
		/*
		String parent = driver.getWindowHandle();
		String popupwindow = null;
		Set<String> windows1 = driver.getWindowHandles();
		Iterator<String> Iterator = windows1.iterator();
		while(Iterator.hasNext()) {
			popupwindow = Iterator.next();
		}
		driver.switchTo().window(popupwindow).close();
		driver.switchTo().window(parent);
		*/
		
		
		try {
			System.out.println("Title "+driver.getTitle());
			wait.until(ExpectedConditions.titleContains("Launchpad Landing Page"));
			driver.getTitle().contains("Launchpad Landing Page");
		}catch(Exception e) {
			e.printStackTrace();
		}
		WebElement App = driver.findElement(By.xpath("//div[@id='"+ApplicationName+"']"));
		wait.until(ExpectedConditions.visibilityOf(App));
		if(App.isDisplayed()) {
			String AppName= App.getText();
			App.click();
			sleep(10000);
			try {
				wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				Set<String> windows = driver.getWindowHandles();
				if(windows.size()!=1) {
					String Parent = windows.toArray()[0].toString();
					String child = windows.toArray()[1].toString();
					driver.switchTo().window(Parent);
					driver.close();
					driver.switchTo().window(child);

				}
				System.out.println("Title is: "+driver.getTitle()+",  Dashboard name is: "+DashboardName);
				
				if((driver.getTitle().contains(DashboardName)));
					 getScreenshots(driver, browserName, className, testMethodName, "clickApp",test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"DemoHub LandingPage", "DemoHub LandingPage", "Click on "+AppName+" App", AppName+" App should be clickable.", DashboardName+" - App is displayed and clicked", "Pass","Yes");
				}catch(Exception e) {
					 getScreenshots(driver, browserName, className, testMethodName, "clickAppFail",test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickAppFail",test,"DemoHub LandingPage", "DemoHub LandingPage", "Click on "+AppName+" App", AppName+" App should be clickable.", DashboardName+" - App is not clicked", "Fail","Yes");
					
				}
		}else {
			getScreenshots(driver, browserName, className, testMethodName, "AppFail",test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"AppFail",test,"DemoHub LandingPage", "DemoHub LandingPage","Click on "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" is not displayed and not clicked", "Fail","Yes");
		}
	
	}catch (NoSuchElementException e) {
		e.printStackTrace();
		 getScreenshots(driver, browserName, className, testMethodName, "clickApp"+ApplicationName,test);
		CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp"+ApplicationName,test,"DemoHub LandingPage", "DemoHub LandingPage","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
		
		throw e;
	}catch (NullPointerException e) {
		e.printStackTrace();
		CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"DemoHub LandingPage", "DemoHub LandingPage","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
		getScreenshots(driver, browserName, className, testMethodName,  "clickApp",test);
		
		throw e;
	}catch (Exception e) {
		e.printStackTrace();
		CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"DemoHub LandingPage", "DemoHub LandingPage","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
		
		
		throw e;
	}
	return driver;			
	
}

/*
	
	
	public WebDriver clickLaunchPadApp(ExtentTest test, String browserName, String className, String DeploymentType, String ApplicationName, String DashboardName) throws Exception{
		Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofMinutes(1));
	    String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
	    getScreenshots(driver, browserName, className, testMethodName,"Click on Stack",test);
		try {
			try {
				System.out.println("Title "+driver.getTitle());
				wait.until(ExpectedConditions.titleContains("Launchpad Landing Page"));
				driver.getTitle().contains("Launchpad Landing Page");
			}catch(Exception e) {
				e.printStackTrace();
			}
			sleep(10000);
			WebElement App = driver.findElement(By.xpath("//div[@id='"+ApplicationName+"']"));
			wait.until(ExpectedConditions.visibilityOf(App));
			if(App.isDisplayed()) {
				String AppName= App.getText();
				App.click();
				sleep(10000);
				try {
					

					String parentWindowHandler = driver.getWindowHandle(); // Store your parent window
					String subWindowHandler = null;

					Set<String> handles = driver.getWindowHandles(); // get all window handles

					Iterator<String> iterator = handles.iterator();
					while (iterator.hasNext()) {
						subWindowHandler = iterator.next();
					}
					driver.switchTo().window(subWindowHandler).close(); // switch to popup window

					wait = new WebDriverWait(driver, Duration.ofSeconds(50));
					Set<String> windows = driver.getWindowHandles();
					Iterator<String> it = windows.iterator();
					String parentId = it.next();
					String childId = it.next();
					driver.switchTo().window(childId);
					//sleep(10000);
				driver.navigate().refresh();
					sleep(30000);

					System.out.println("Title is: "+driver.getTitle()+",  Dashboard name is: "+DashboardName);
					
					if((driver.getTitle().contains(DashboardName)));
						 getScreenshots(driver, browserName, className, testMethodName,"clickApp",test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"DemoHub LandingPage", "DemoHub LandingPage", "Click on "+AppName+" App", AppName+" App should be clickable.", DashboardName+" - App is displayed and clicked", "Pass","Yes");
					}catch(Exception e) {
						 getScreenshots(driver, browserName, className, testMethodName,"clickAppFail",test);
							CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickAppFail",test,"DemoHub LandingPage", "DemoHub LandingPage", "Click on "+AppName+" App", AppName+" App should be clickable.", DashboardName+" - App is not clicked", "Fail","Yes");
						
					}
			}else {
				getScreenshots(driver, browserName, className, testMethodName,"AppFail",test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,"AppFail",test,"DemoHub LandingPage", "DemoHub LandingPage","Click on "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" is not displayed and not clicked", "Fail","Yes");
			}
		
		}catch (NoSuchElementException e) {
			e.printStackTrace();
			 getScreenshots(driver, browserName, className, testMethodName,"clickApp"+ApplicationName,test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp"+ApplicationName,test,"DemoHub LandingPage", "DemoHub LandingPage","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
			
			throw e;
		}catch (NullPointerException e) {
			e.printStackTrace();
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"DemoHub LandingPage", "DemoHub LandingPage","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
			getScreenshots(driver, browserName, className, testMethodName,  "clickApp",test);
			
			throw e;
		}catch (Exception e) {
			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName,  "clickApp",test);

			CSVWriter.ExtentReporting(browserName, className, testMethodName,"clickApp",test,"DemoHub LandingPage", "DemoHub LandingPage","Click "+ApplicationName+" App", ApplicationName+" App should be clickable.", ApplicationName+" App is not displayed and not clicked", "Fail","Yes");
			
			
			throw e;
		}
		return driver;			
		
	}
		
*/
}
