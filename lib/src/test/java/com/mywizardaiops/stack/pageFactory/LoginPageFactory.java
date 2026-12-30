package com.mywizardaiops.stack.pageFactory;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.mywizardaiops.utilitymthds.utilitymethods;
import com.mywizardaiops.utilitymthds.CSVFileWriter;
import com.mywizardaiops.utilitymthds.ExtentTests;
import com.mywizardaiops.utilitymthds.stackCommonMethods;
import com.mywizardaiops.utilitymthds.*;


public class LoginPageFactory extends stackCommonMethods {

	WebDriver driver;
	String pageTitle;
	CSVFileWriter CSVWriter;
	ExtentReports extent;
	
public LoginPageFactory(WebDriver driver, CSVFileWriter CSVWriter){
	this.driver=driver;
	this.CSVWriter = CSVWriter;
	this.extent = ExtentTests.extent;
	PageFactory.initElements(driver, this);
}
/**
 * All WebElements are identified by @FindBy annotation
 */

	@FindBy(css="input#username")
	WebElement userSplunk;
	
	@FindBy(css="input#password")
	WebElement passwordSplunk;
	
	@FindBy(className="barone")
	WebElement titleText;

	@FindBy(css="input.splButton-primary.btn")
	WebElement loginSplunk;
	
	
	public void setUserName(String strUserName){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(userSplunk));
        userSplunk.sendKeys(strUserName);
    }

    public void setPassword(String strPassword){
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(passwordSplunk));
		passwordSplunk.sendKeys(strPassword);
    }

    public String getLoginTitle(){
     return titleText.getText();

    }

    public WebDriver loginSplunk(ExtentTest test, String browserName, String className, String strUserName, String strPasword, String user){
    	pageTitle= user+"Login Page";
        String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
        try{
        	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        	pageTitle="Login Page";
        	pageload(driver);
        	this.setUserName(strUserName);
        	this.setPassword(strPasword);
        	loginSplunk.click();
        	CSVWriter.ExtentReporting(browserName, className, testMethodName,"loginSplunk",test,pageTitle, pageTitle,  "Log in with Username: "+strUserName,"Login shoulld be successful", "Logged in with Username: "+strUserName, "Pass","Yes");
        	do {
        		//   Thread.// sleep(3000);
        	}while(driver.getTitle().contains("Login"));
        	
    	   	CSVWriter.ExtentReporting(browserName, className, testMethodName,"loginSplunk",test,"Splunk Home Page", "Splunk Home Page",  "Verify if Splunk Page is dispalyed.", "Splunk Home Page should be navigated.", driver.getTitle()+" title is displayed", "Pass","Yes");
    	   	driver.manage().window().maximize();
        	
        }catch(TimeoutException e){
        	//e.printStackTrace();
        	CSVWriter.ExtentReporting(browserName, className, testMethodName,"loginSplunk",test,pageTitle, pageTitle,  "Log in with Username: "+strUserName, "Login shoulld be successful", "Did not logged in with Username: "+strUserName, "Fail","Yes");
        	getScreenshots(driver, browserName, className, testMethodName,  loginSplunk,test);
        	throw e;
        }catch(Exception e){
        	//e.printStackTrace();
        	CSVWriter.ExtentReporting(browserName, className, testMethodName,"loginSplunk",test,pageTitle, pageTitle,  "Log in with Username: "+strUserName, "Login shoulld be successful", "Did not logged in with Username: "+strUserName, "Fail","Yes");
        	getScreenshots(driver, browserName, className, testMethodName,  loginSplunk,test);
        	throw e;
        }finally{
        	return driver;
        }
    }
    
    @FindBy(css = "input[type='email']")
	WebElement EmailInput;
	@FindBy(css = " input[value='Next']")
	WebElement EmailNext;
	@FindBy(css = "input[placeholder='Password']")
	WebElement PwdInput;
	@FindBy(xpath = "//span[text()='Sign in']")
	WebElement SignInold;
	@FindBy(xpath="//input[@type='submit']")
	WebElement SignIn;
	@FindBy(css = "input[value='Yes']")
	WebElement StaySignedInAsYes;
	
	public WebDriver login(ExtentTest test, String browserName, String className, String email, String password){
		
		    pageTitle= "Login Page";
	        String testMethodName = new Object(){}.getClass().getEnclosingMethod().getName();
	        getScreenshots(driver, browserName, className, testMethodName, "Login Page",test);
		        try{
			        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			        pageTitle="Login Page";
			        pageload(driver);
			        wait.until(ExpectedConditions.elementToBeClickable(EmailInput));
			        EmailInput.clear();
			        EmailInput.sendKeys(email);
					//EmailInput.sendKeys("T4850.04.funtest@accenture.com");
			        wait.until(ExpectedConditions.elementToBeClickable(EmailNext));
			        EmailNext.click();
			        wait.until(ExpectedConditions.elementToBeClickable(PwdInput));
			        PwdInput.clear();
			        PwdInput.sendKeys(password);
					//PwdInput.sendKeys("q\}i8ZKk2]i29QU)g1}x");
			        wait.until(ExpectedConditions.elementToBeClickable(SignIn));
			        SignIn.click();
			     
			        pageload(driver);
			     /*   try {
			        wait.until(ExpectedConditions.elementToBeClickable(StaySignedInAsYes));
			        StaySignedInAsYes.click();}catch(Exception e) {
			        	
			        }
*/
			        getScreenshots(driver, browserName, className, testMethodName, "login",test);
			        CSVWriter.ExtentReporting(browserName, className, testMethodName,"login",test,pageTitle, pageTitle,  "Log in with email: "+email,"Login shoulld be successful", "Logged in with email: "+email, "Pass","No");
			        do {
			        //   Thread.// sleep(3000);
					System.out.println("Loading loop");
					sleep(5000);
			        }while(driver.getTitle().contains("Loading"));

			        System.out.println(driver.getTitle()+" is opened");
			        getScreenshots(driver, browserName, className, testMethodName, "login",test);
			        CSVWriter.ExtentReporting(browserName, className, testMethodName,"login",test,"Splunk Home Page", "Splunk Home Page",  "Verify if Splunk Page is dispalyed.", "Splunk Home Page should be navigated.", driver.getTitle()+" title is displayed", "Pass","Yes");
			        driver.manage().window().maximize();
			        getScreenshots(driver, browserName, className, testMethodName, "Splunk page",test);
		         
		        }catch(TimeoutException e){
			        e.printStackTrace();
			        getScreenshots(driver, browserName, className, testMethodName,  "login",test);
			        CSVWriter.ExtentReporting(browserName, className, testMethodName,"login",test,pageTitle, pageTitle,   "Log in with email: "+email,"Login should be successful", "Did not logged in with email: "+email, "Fail","Yes");
			     
			        throw e;
		        }catch(Exception e){
			        e.printStackTrace();
			        CSVWriter.ExtentReporting(browserName, className, testMethodName,"login",test,pageTitle, pageTitle, "Log in with email: "+email,"Login shoulld be successful", "Did not logged in with email: "+email, "Fail","Yes");
			        getScreenshots(driver, browserName, className, testMethodName,  "login",test);
			        throw e;
		        }finally{
		        	return driver;
		        }
		    

	}
}
