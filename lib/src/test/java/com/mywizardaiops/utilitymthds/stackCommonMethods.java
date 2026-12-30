package com.mywizardaiops.utilitymthds;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import org.apache.commons.io.FileUtils;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.io.SAXReader;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.observer.entity.MediaEntity.MediaEntityBuilder;




public class stackCommonMethods extends utilitymethods{
	
	
	public Boolean pageload(WebDriver driver) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		System.out.println(((JavascriptExecutor) driver).executeScript("return document.readyState"));
		return wait.until(webdriver -> ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete"));
	}
	
	public void sleep(long timeinsec) {
		try {
			   Thread.sleep(timeinsec);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
	}
	
	public void getScreenshots(WebDriver driver,String browserNameName, String className, String testMethodName, WebElement PanelLogo,ExtentTest test)  {
//     
      // Create reference of TakesScreenshot
      TakesScreenshot ts=(TakesScreenshot)driver;

      // Call method to capture screenshot
      File sourcepath = ts.getScreenshotAs(OutputType.FILE);

      // Copy files to specific location here it will save all screenshot in our project home directory and
      // result.getName() will return name of test case so that screenshot name will be same
      File destinationpath;
      try {
          String imagePath="./Report/Spark/Screenshots/"+browserNameName+"/"+className+"/"+PanelLogo.getText()+".png";
          FileUtils.copyFile(sourcepath, new File(imagePath));
           destinationpath = new File("./Screenshots/"+browserNameName+"/"+className+"/"+PanelLogo.getText()+".png");                    
      }catch (Exception e) {

           destinationpath = new File("./Screenshots/"+browserNameName+"/"+className+"/"+".png");  
      }

      try {
          FileUtils.copyFile(sourcepath, destinationpath);
      } catch (IOException e) {
          // TODO Auto-generated catch block
          //e.printStackTrace();
      }

  }
	public void getScreenshots(WebDriver driver ,String browserNameName, String className, String testMethodName, String PanelText, ExtentTest test)  {
		try {
				// Create reference of TakesScreenshot
		        TakesScreenshot ts=(TakesScreenshot)driver;
		        sleep(3000);
		        
		        // Call method to capture screenshot
		        File sourcepath = ts.getScreenshotAs(OutputType.FILE);
		        sleep(3000);
		        // Copy files to specific location here it will save all screenshot in our project home directory and
		        // result.getName() will return name of test case so that screenshot name will be same
		        File destinationpath;
				try {
					//testMethodName
					String imagePath="./Report/Spark/Screenshots/"+browserNameName+"/"+className+"/"+PanelText+".png";
					//System.out.println(imagePath);
 
					FileUtils.copyFile(sourcepath, new File(imagePath));
					 sleep(3000);
				}catch (Exception e) {
					e.printStackTrace();
				}
		  
		       // // System.out.println("Screenshot taken");
		}catch(Exception e) {
			e.printStackTrace();
		}
    }
	
	public void ScreenshotMethod(WebDriver driver, String fileName) {

		try {

			File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(srcFile,
					new File(System.getProperty("user.dir") + "/Screenshots/DashboardCheck/" + fileName + ".png"));

			System.out.println("The file path in the screenshot captured method - " + System.getProperty("user.dir"));

		} catch (Exception e) {
			// TODO: handle exception

			System.out.println("ScreenshotMethod " + e);

		}
	}
	public static void screenshotRobot(ExtentTest test, WebDriver driver,WebElement webElement) {



		try {
			webElement = (WebElement) ((JavascriptExecutor)driver).executeScript("return document.querySelector('storm-watch').shadowRoot.querySelector('tiles-settings').shadowRoot.querySelector('#grid-drop')");

		Robot robotObj = new Robot();



		Thread.sleep(2000);



		robotObj.keyPress(KeyEvent.VK_CONTROL);
		robotObj.keyPress(KeyEvent.VK_SHIFT);
		robotObj.keyPress(KeyEvent.VK_I);



		robotObj.keyRelease(KeyEvent.VK_CONTROL);
		robotObj.keyRelease(KeyEvent.VK_SHIFT);
		robotObj.keyRelease(KeyEvent.VK_I);



		Thread.sleep(3000);



		robotObj.keyPress(KeyEvent.VK_CONTROL);
		robotObj.keyPress(KeyEvent.VK_SHIFT);
		robotObj.keyPress(KeyEvent.VK_C);



		robotObj.keyRelease(KeyEvent.VK_CONTROL);
		robotObj.keyRelease(KeyEvent.VK_SHIFT);
		robotObj.keyRelease(KeyEvent.VK_C);



		Thread.sleep(3000);



		webElement.click();



		Thread.sleep(3000);



		robotObj.keyPress(KeyEvent.VK_CONTROL);
		robotObj.keyPress(KeyEvent.VK_SHIFT);
		robotObj.keyPress(KeyEvent.VK_C);



		robotObj.keyRelease(KeyEvent.VK_CONTROL);
		robotObj.keyRelease(KeyEvent.VK_SHIFT);
		robotObj.keyRelease(KeyEvent.VK_C);



		Thread.sleep(3000);



		robotObj.keyPress(KeyEvent.VK_CONTROL);
		robotObj.keyPress(KeyEvent.VK_SHIFT);
		robotObj.keyPress(KeyEvent.VK_P);



		robotObj.keyRelease(KeyEvent.VK_CONTROL);
		robotObj.keyRelease(KeyEvent.VK_SHIFT);
		robotObj.keyRelease(KeyEvent.VK_P);



		Thread.sleep(3000);



		for (int iterationCount = 0; iterationCount <= 45; iterationCount++) {



		robotObj.keyPress(KeyEvent.VK_UP);
		robotObj.keyRelease(KeyEvent.VK_UP);



		}



		Thread.sleep(3000);



		robotObj.keyPress(KeyEvent.VK_ENTER);
		robotObj.keyRelease(KeyEvent.VK_ENTER);



		Thread.sleep(3000);



		robotObj.keyPress(KeyEvent.VK_CONTROL);
		robotObj.keyPress(KeyEvent.VK_SHIFT);
		robotObj.keyPress(KeyEvent.VK_I);



		robotObj.keyRelease(KeyEvent.VK_CONTROL);
		robotObj.keyRelease(KeyEvent.VK_SHIFT);
		robotObj.keyRelease(KeyEvent.VK_I);



		} catch (AWTException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		} catch (InterruptedException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
		}

	}
	public void checkwindowHandles(ExtentTest test,WebDriver driver, CSVFileWriter CSVWriter,  String browserName, String className, String testMethodName,String TestScript, int ParentWindow, int childWindow) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		try {
			Set<String> windows = driver.getWindowHandles(); 
			int n = windows.size();
			CSVWriter.regressionWriteCsvList( test, TestScript, TestScript,TestScript, "Verify number of window handles opened", "There are "+n+" handles opened", "Info");
			if(n>1) {
			String Parent = windows.toArray()[ParentWindow].toString(); 
			String child =windows.toArray()[childWindow].toString(); 	
			driver.switchTo().window(child);
			pageload(driver);
			System.out.println(driver.getTitle());
			CSVWriter.regressionWriteCsvList(test,TestScript, TestScript,TestScript, "Verify moving to child window handle", "Child window "+driver.getTitle()+" is opened", "Info");
			driver.close();
			driver.switchTo().window(Parent);
			CSVWriter.regressionWriteCsvList( test, TestScript, TestScript,TestScript, "Verify moving to parent window handle", "Parent window "+driver.getTitle()+" is opened", "Info");
			System.out.println("Title is : "+driver.getTitle());
			CSVWriter.regressionWriteCsvList( test, TestScript, TestScript,TestScript, "Verify moving to parent window handle", "Parent window "+driver.getTitle()+" is opened", "Pass");

			
		}else{
			CSVWriter.regressionWriteCsvList(test, TestScript, TestScript,TestScript, "Verify number of window handles opened", "There are "+n+" handles opened", "Info");

		}
		}
catch(Exception e) {
			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "Window Handles",test);
			CSVWriter.regressionWriteCsvList( test, TestScript, TestScript,TestScript, "Verify moving to parent window handle", "Parent window is not opened ", "Fail");


		}
		
	}
	public void openchildWindow(ExtentTest test,WebDriver driver, CSVFileWriter CSVWriter,  String browserName, String className, String testMethodName,String TestScript, int ParentWindow, int childWindow) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		try {
			Set<String> windows = driver.getWindowHandles(); 
			int n = windows.size();
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"openchildWindow", test, TestScript, TestScript,TestScript, "Verify number of window handles opened", "There are "+n+" handles opened", "Info","Yes");
			String Parent = windows.toArray()[ParentWindow].toString(); 
			String child =windows.toArray()[childWindow].toString(); 
			driver.switchTo().window(Parent);
			driver.switchTo().window(child);
			getScreenshots(driver, browserName, className, testMethodName,  "openchildWindow",test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"openchildWindow", test, TestScript, TestScript,TestScript, "Verify moving to child window handle", "Child window "+driver.getTitle()+" is opened", "Info","Yes");
            

			
		}catch(Exception e) {
			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "Window Handles",test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,"openchildWindow", test, TestScript, TestScript,TestScript, "Verify moving to child window handle", "Child window is not opened", "Fail","Yes");
			//CSVWriter.regressionWriteCsvList(test, TestScript, TestScript,TestScript, "Verify moving to child window handle", "Child window is not opened", "Fail");

			getScreenshots(driver, browserName, className, testMethodName,  "openchildWindow",test);

		}
		}
	
}