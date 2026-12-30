package com.mywizardaiops.utilitymthds;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.io.File;
import java.io.IOException;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentTest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;


public class utilitymethods extends General_methods{
	
	/*
	* param by - locator of the element where you enter the path of the file
	* param fileName – name of the file to be uploaded
	*/
	public void uploadFile(RemoteWebDriver driver, By by, String fileName)
	    {
	        try
	        {
		    WebElement element = driver.findElement(by);
		    LocalFileDetector detector = new LocalFileDetector();
		    String path = new File("src/test/resources/testdata/").getAbsolutePath() 
		    +"/"+ fileName;
		    File file = detector.getLocalFile(path);
//		    ((RemoteWebElement) element).setFileDetector(detector);
		    element.sendKeys(file.getAbsolutePath());
	        }
	        catch (Exception e)
	        {
	            //e.printStackTrace();
	            Assert.fail("Your message goes here");
	        }
	    }
	
	
	public String returncalmonthnumber(String calmonthname) {
		String calmonthnumber ="";
		switch(calmonthname) {
		case "January":
			calmonthnumber = "1";
			break;
		case "February":
			calmonthnumber = "2";
			break;
		case "March":
			calmonthnumber = "3";
			break;
		case "April":
			calmonthnumber = "4";
			break;
		case "May":
			calmonthnumber = "5";
			break;
		case "June":
			calmonthnumber = "6";
			break;
		case "July":
			calmonthnumber = "7";
			break;
		case "August":
			calmonthnumber = "8";
			break;
		case "September":
			calmonthnumber = "9";
			break;
		case "October":
			calmonthnumber = "10";
			break;
		case "November":
			calmonthnumber = "11";
			break;
		case "December":
			calmonthnumber = "12";
			break;
		}
	
		
		return calmonthnumber;
	}
	
	 public void setAttribute(WebDriver driver, WebElement element, String attName, String attValue) {
		 JavascriptExecutor js = ((JavascriptExecutor)driver) ;
		 // System.out.println(element.getAttribute(attName));
//		 js.executeScript("arguments[0].setAttribute(arguments[1], arguments[2]);", 
//	                element, attName, attValue);

		 js.executeScript(element+".setAttribute('"+attName+"', ' ')");
	 }
	        

	public void clicklistofWebElements_method(List<WebElement> listofElements) {
		for(WebElement checkbox: listofElements) {
			checkbox.click();	
		}
	}
	
	public void clearTextFields(WebElement element) {
		element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
		
		element.sendKeys(Keys.chord(Keys.CONTROL, "x"));
		
//		// System.out.println(" Deleted ");
	}
	
	public void getScreenshots(WebDriver driver,String browserNameName, String className, String testMethodName, WebElement PanelLogo)  {
//		// System.out.println("Screenshot time start"+timestamp());
		// Create reference of TakesScreenshot
        TakesScreenshot ts=(TakesScreenshot)driver;
        
        // Call method to capture screenshot
        File sourcepath = ts.getScreenshotAs(OutputType.FILE);
        
        // Copy files to specific location here it will save all screenshot in our project home directory and
        // result.getName() will return name of test case so that screenshot name will be same
        File destinationpath;
		try {
			 destinationpath = new File("./Screenshots/"+browserNameName+"/"+className+"/"+testMethodName+"/"+PanelLogo.getText()+"_"+timestamp()+".png");                    
		}catch (Exception e) {

			 destinationpath = new File("./Screenshots/"+browserNameName+"/"+className+"/"+testMethodName+"/_"+timestamp()+".png");  
		}

        try {
			FileUtils.copyFile(sourcepath, destinationpath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			//e.printStackTrace();
		}
        
       // // System.out.println("Screenshot taken");

//		// System.out.println("Screenshot time end"+timestamp());
    }
	
	public void getScreenshots(WebDriver driver ,String browserNameName, String className, String testMethodName, String PanelText, ExtentTest test)  {
		try {
				// Create reference of TakesScreenshot
		        TakesScreenshot ts=(TakesScreenshot)driver;
		        
		        // Call method to capture screenshot
		        File sourcepath = ts.getScreenshotAs(OutputType.FILE);
		        
		        // Copy files to specific location here it will save all screenshot in our project home directory and
		        // result.getName() will return name of test case so that screenshot name will be same
		        File destinationpath;
				try {
					
					String imagePath="./Report/Spark/Screenshots/"+browserNameName+"/"+className+"/"+PanelText+".png";
					//System.out.println(imagePath);
 
					destinationpath = new File("./Screenshots/"+browserNameName+"/"+className+"/"+PanelText+".png");                    
					FileUtils.copyFile(sourcepath, new File(imagePath));					
				}catch (Exception e) {
					destinationpath = new File("./Screenshots/"+browserNameName+"/"+className+"/"+PanelText+".png");                    
				}
		
		        try {

					FileUtils.copyFile(sourcepath, destinationpath);
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
		        
		       // // System.out.println("Screenshot taken");
		}catch(Exception e) {
			e.printStackTrace();
		}
    }
	
	public void getScreenshots(WebDriver driver ,String browserNameName, String className, String testMethodName, String PanelText)  {
		try {
				// Create reference of TakesScreenshot
		        TakesScreenshot ts=(TakesScreenshot)driver;
		        
		        // Call method to capture screenshot
		        File sourcepath = ts.getScreenshotAs(OutputType.FILE);
		        
		        // Copy files to specific location here it will save all screenshot in our project home directory and
		        // result.getName() will return name of test case so that screenshot name will be same
		        File destinationpath;
				try {
					 destinationpath = new File("./Screenshots/"+browserNameName+"/"+className+"/"+testMethodName+"/"+PanelText+timestamp()+".png");                    
				}catch (Exception e) {
		
					 destinationpath = new File("./Screenshots/"+browserNameName+"/"+className+"/"+testMethodName+"/_"+timestamp()+".png");  
				}
		
		        try {
					FileUtils.copyFile(sourcepath, destinationpath);
				} catch (IOException e) {
					// TODO Auto-generated catch block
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

	
	public boolean compareImage(String fileAA, String fileBB) {
		try {
			System.out.println(fileAA);
			String fileA_Location = System.getProperty("user.dir") + "/Screenshots/DashboardCheck/"+fileAA;
			String fileB_Location = System.getProperty("user.dir") + "/Screenshots/DashboardCheck/"+fileBB;

			System.out.println("The file path in the compare image method - " + fileA_Location);

			File fileA = new File(fileA_Location);
			File fileB = new File(fileB_Location);

			BufferedImage biA = ImageIO.read(fileA);
			DataBuffer dbA = biA.getData().getDataBuffer();
			int sizeA = dbA.getSize();
			BufferedImage biB = ImageIO.read(fileB);
			DataBuffer dbB = biB.getData().getDataBuffer();
			int sizeB = dbB.getSize();

			if (sizeA == sizeB) {
				for (int i = 0; i < sizeA; i++) {
					if (dbA.getElem(i) != dbB.getElem(i)) {
						return false;
					}
				}
				return true;
			} else {
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Failed to compare image files ..." + e);
			return false;
		}
	}

	
	
   //Timestamp method will be called to save files based on time. Else, WebElement with same Text if exists will be overridden
   public String timestamp() 
   {
    return new SimpleDateFormat("yyyy-MM-dd HH-mm-ss").format(new Date());
   }
   
   public String timestampin24h() 
   {
    return new SimpleDateFormat("HH:mm").format(new Date());
   }
   
   public String timestampinMonth() 
   {
    return new SimpleDateFormat("dd").format(new Date());
   }
   public String timestampinYear() 
   {
    return new SimpleDateFormat("MM").format(new Date());
   }
	
	public void selectvaluesfromdropdown(List<WebElement> Dropdown_WebElement, String Value) {
		for(WebElement value_webelement : Dropdown_WebElement)
		{
			if(value_webelement.getText().equalsIgnoreCase(Value))
				value_webelement.click();
		}
	}

	public Timestamp getTime() {
		java.util.Date date = new java.util.Date();
		Timestamp timestamp1 = new Timestamp(date.getTime());
		return timestamp1;
	}

	  public Object[] TimeDifference(Timestamp timestamp1, Timestamp timestamp2) {
	 
	   
	 
	     // create a calendar and assign it the same time
	    Calendar cal = Calendar.getInstance();
	    cal.setTimeInMillis(timestamp1.getTime());
	 
	    // add a bunch of seconds to the calendar 
	    cal.add(Calendar.SECOND, 98765);
	 
	 
	    // get time difference in seconds
	    long milliseconds = timestamp2.getTime() - timestamp1.getTime();
	    int seconds = (int) milliseconds / 1000;
	 
	    // calculate hours minutes and seconds
	    int hours = seconds / 3600;
	    int minutes = (seconds % 3600) / 60;
	    seconds = (seconds % 3600) % 60;
	 
	 
	    // System.out.println("timestamp1: " + timestamp1);
	    // System.out.println("timestamp2: " + timestamp2);
	 
	    // System.out.println("Difference: ");
	    // System.out.println(" Hours: " + hours);
	    // System.out.println(" Minutes: " + minutes);
	    // System.out.println(" Seconds: " + seconds);
	    
	    Object[] timediff = new Object[3];
	    timediff[0]= hours;
	    timediff[1]= minutes;
	    timediff[2]= seconds;
	    
	    return timediff;
	  }
	
	
//	public void timeRangePicker(ExtentTest test,WebDriver driver, CSVFileWriter CSVWriter, WebElement DashboardName,
//			WebElement TimeRangePicker, WebElement Advanced, WebElement AdvancedTitle, WebElement EarliestInput, WebElement LatestInput,
//			String EarlierstValue, String LatestValue, WebElement ApplyTimeSelection) {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
//		
//		//Time Range Dropdown
//		wait.until(ExpectedConditions.visibilityOf(TimeRangePicker));
//		TimeRangePicker.click();
//		
//		wait.until(ExpectedConditions.visibilityOf(Advanced));
////		// System.out.println(AdvancedTitle.getText());
//		if(!AdvancedTitle.getText() .contains("open")) {
//			Advanced.click();
//		}
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//		int size=EarliestInput.getAttribute("value").length();
//		for(int i=0;i<size;i++) {
//			EarliestInput.sendKeys(Keys.BACK_SPACE);
//		}
//			
//		EarliestInput.sendKeys(EarlierstValue);
//
//		CSVWriter.regressionWriteCsvList(test,DashboardName.getText(), "Time Picker - Advanced","",EarlierstValue +" is set to Earliest","", "Info");
////		try {
////			//   Thread.// sleep(3000);
////		} catch (InterruptedException e1) {
////			// TODO Auto-generated catch block
////			e1.printStackTrace();
////		}
//
//		LatestInput.click();
//		
//		size=LatestInput.getAttribute("value").length();
//		for(int i=0;i<size;i++) {
//			LatestInput.sendKeys(Keys.BACK_SPACE);
//		}
//		LatestInput.sendKeys(LatestValue);
//
//		EarliestInput.click();
//		CSVWriter.regressionWriteCsvList(test,DashboardName.getText(), "Time Picker - Advanced","",LatestValue +" is set to Latest","", "Info");
//
//		CSVWriter.regressionWriteCsvList(test,DashboardName.getText(), "Time Picker - Advanced","Custom time is applied","","", "Info");
//		
//		
//		
//		getScreenshots(driver, ApplyTimeSelection);
//
//		js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", ApplyTimeSelection);
//		ApplyTimeSelection.click();
//		CSVWriter.regressionWriteCsvList(test,DashboardName.getText(), "Custom time is applied","Custom time is applied","Earliest Input : "+EarlierstValue +" and LatestInput : "+LatestValue+ "is selected","As expected.", "Info");
//		
//		
//	}
	
	protected int largest(int arr[], int n) 
	{ 
	    int i; 
	      
	    // Initialize maximum element 
	    int max = arr[0]; 
	  
	    // Traverse array elements  
	    // from second and compare 
	    // every element with current max  
	    for (i = 1; i < n; i++) 
	        if (arr[i] > max) 
	            max = arr[i]; 
	  
	    return max; 
	} 
//	public void searchtimeRangePicker(ExtentTest test,WebDriver driver, CSVFileWriter CSVWriter, WebElement DashboardName,
//			WebElement TimeRangePicker, WebElement Advanced, WebElement AdvancedTitle, WebElement EarliestInput, WebElement LatestInput,
//			String EarlierstValue, String LatestValue, WebElement ApplyTimeSelection) {
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
//		
//		//Time Range Dropdown
//		wait.until(ExpectedConditions.visibilityOf(TimeRangePicker));
//		TimeRangePicker.click();
//		
//		wait.until(ExpectedConditions.visibilityOf(Advanced));
////		// System.out.println(AdvancedTitle.getText());
//		if(!AdvancedTitle.getAttribute("class") .contains("down")) {
//			Advanced.click();
//		}
//		JavascriptExecutor js = (JavascriptExecutor)driver;
//
//		wait.until(ExpectedConditions.visibilityOf(EarliestInput));
//		js.executeScript("arguments[0].setAttribute('value', '')", EarliestInput);
//		
////		// System.out.println("EarliestInput "+EarliestInput.getAttribute("value"));
//		
//		EarliestInput.clear();
//		
//		EarliestInput.sendKeys(EarlierstValue);
//		
//		getScreenshots(driver, EarliestInput);
//		
//		LatestInput.clear();
//		LatestInput.sendKeys(LatestValue);
//		
//
//		
//		js.executeScript("arguments[0].setAttribute('value', '"+LatestValue+"')", LatestInput);
//		getScreenshots(driver, LatestInput);
////		// System.out.println("LatestInput "+LatestInput.getAttribute("value"));
//		
//		getScreenshots(driver, LatestInput);
////		// System.out.println("LatestInput "+LatestInput.getAttribute("value"));
//
//		 js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", EarliestInput);
//		 js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", LatestInput);
////		try { 
////			//   Thread.// sleep(60000); 
////		} catch (InterruptedException e) { // TODO Auto-generated catch block
////			//e.printStackTrace(); 
////		} 
//
//		 js.executeScript("arguments[0].setAttribute('style', 'background: yellow; border: 2px solid red;');", ApplyTimeSelection);
//		js.executeScript("arguments[0].click();",ApplyTimeSelection);
//		
//		getScreenshots(driver, ApplyTimeSelection);
//		//ApplyTimeSelection.click();
//		
////		try { 
////			//   Thread.// sleep(60000); 
////		} catch (InterruptedException e) { // TODO Auto-generated catch block
////			//e.printStackTrace(); 
////		} 
//		CSVWriter.regressionWriteCsvList(test,DashboardName.getText(), "Custom time is applied","Custom time is applied","Earliest Input : "+EarlierstValue +" and LatestInput : "+LatestValue+ "is selected","As expected.", "Info");
//		
//		
//	}
	
	public boolean AttributeValueMatches(WebDriver driver, WebElement element, String value) {
		boolean flag = false;
		try{
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.attributeToBe(element,"value", value));
			flag=true;
		}catch(Exception e) {
			//e.printStackTrace();
		}
		return flag;
	}
	
	public String getsimplecharacters_input() {
		int leftLimit = 97; // letter 'a'
		int rightLimit = 122; // letter 'z'
		int targetStringLength = 15;
		Random random = new Random();
		StringBuffer buffer = new StringBuffer(targetStringLength);

		/*********** Using For loop - Simple Random String ***********/

		for (int i = 0; i < targetStringLength; i++) {
			int nextRandomChar = leftLimit + (int) (random.nextFloat() * (rightLimit - leftLimit + 1));
			buffer.append((char) nextRandomChar);
		}
		String generatedString = buffer.toString();
//		// System.out.println("Sample Randomly generated String 1: " + generatedString);
		
		return generatedString;
	}
	
	public String getNumbers_input() {
		int targetStringLength = 3;
		/*********** Random String with Numbers ***********/

		// chose a Character random from this String
		String AlphaNumericString =  "0123456789";
		
		// create StringBuffer size of AlphaNumericString
		StringBuilder sb_resultstring = new StringBuilder(targetStringLength);
		for (int i = 0; i < targetStringLength; i++) {

			// generate a random number between 0 to AlphaNumericString variable length
			int index = (int) (AlphaNumericString.length() * Math.random());
			// add Character one by one in end of sb_resultstring
			sb_resultstring.append(AlphaNumericString.charAt(index));
		}
		return sb_resultstring.toString();
		
	}
	
	public String getNamewith_() {
		int targetStringLength = 15;
		/*********** Random String with Numbers & Special Characters ***********/

		// chose a Character random from this String
		String AlphaNumericSpecialString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "abcdefghijklmnopqrstuvxyz" + "0123456789" + "<([{\\^-=$!|]})?*+.>!@#%_&";
		
		// create StringBuffer size of AlphaNumericString
		StringBuilder sb_resultstringspecial = new StringBuilder(targetStringLength);

		for (int i = 0; i < targetStringLength; i++) {

			// generate a random number between 0 to AlphaNumericSpecialString variable
			// length with Special Characters
			int index = (int) (AlphaNumericSpecialString.length() * Math.random());
			// add Character one by one in end of sb_resultstringspecial
			sb_resultstringspecial.append(AlphaNumericSpecialString.charAt(index));
		}

//		// System.out.println("Sample Randomly generated (with numbers & Special Charac) String 4: " + sb_resultstringspecial);

		return sb_resultstringspecial.toString();
	}
	
	public String getNamewithspecialcharactersotherthan_() {

		int targetStringLength = 15;
		
		/*********** Random String with Numbers & Special Characters ***********/

		// chose a Character random from this String
		String AlphaNumericSpecialString = "ABCDEFGHIJKLMNOPQRSTUVWXYZ" + "abcdefghijklmnopqrstuvxyz" + "0123456789" + "<([{\\^-=$!|]})?*+.>!@#%_&";
		
		// create StringBuffer size of AlphaNumericString
		StringBuilder sb_resultstringspecial = new StringBuilder(targetStringLength);

		for (int i = 0; i < targetStringLength; i++) {

			// generate a random number between 0 to AlphaNumericSpecialString variable
			// length with Special Characters
			int index = (int) (AlphaNumericSpecialString.length() * Math.random());
			// add Character one by one in end of sb_resultstringspecial
			sb_resultstringspecial.append(AlphaNumericSpecialString.charAt(index));
		}

//		// System.out.println("Sample Randomly generated (with numbers & Special Charac) String 4: " + sb_resultstringspecial);	
		
		return sb_resultstringspecial.toString();
	}
	
	public double getrandomnumberbetweentwo(Double max, Double min) {
			double randomInt=0;
			Random random = new Random();
		      
//		        randomInt = random.nextInt(10);
		        randomInt = Math.floor(Math.random() * (max - min + 1) + min);
//		        // System.out.println( "randomInt = " + randomInt );
	return randomInt;
	}
	
	public String getRandomNamefromList(ArrayList<String> List) {
		String anynames="";
		try {
		Random random = new Random();
		/*
		 * ArrayList<String> names = new ArrayList<String>(); names.add("Bob");
		 * names.add("Jill"); names.add("Tom"); names.add("Brandon");
		 */
		int max = List.size();
		int min = 0;
		 System.out.println("List "+List);
		 System.out.println("size"+max);
		int index = random.nextInt(max);
		 System.out.println("index "+index);
		 
		 anynames = List.get(index);
//		// System.out.println("Your random name is" + anynames + " now!");
		}catch(Exception e) {
			
		}
		return anynames;
	}
	
	public String getNumbers_input(int n) {
		int targetStringLength = n;
		/*********** Random String with Numbers ***********/

		// chose a Character random from this String
		String AlphaNumericString = "0123456789";
		
		// create StringBuffer size of AlphaNumericString
		StringBuilder sb_resultstring = new StringBuilder(targetStringLength);
		for (int i = 0; i < targetStringLength; i++) {

			// generate a random number between 0 to AlphaNumericString variable length
			int index = (int) (AlphaNumericString.length() * Math.random());
			// add Character one by one in end of sb_resultstring
			sb_resultstring.append(AlphaNumericString.charAt(index));
		}
		return sb_resultstring.toString();
		
	}
	
	
	
	/*public void sendkeys(ExtentTest test,WebDriver driver, CSVFileWriter CSVWriter, String TestScript, WebElement element, Keys keys) {
		Actions actions = new Actions(driver);
		actions.sendKeys(element, keys).build().perform();
		if(TestScript.contains("password")) {
			CSVWriter.regressionWriteCsvList(test,TestScript, TestScript, "Enter values", "***** should be enetered.",element.getText()+ " is entered.", "Info");
			
		}else {
			CSVWriter.regressionWriteCsvList(test,TestScript, TestScript, "Enter values", keys+" should be enetered.",element.getText()+ " is entered.", "Info");
		}
		
	}*/
	public int getrandomno(int max) {
		Random random = new Random();
		int randomInt = random.nextInt(max);
		return randomInt;
	}
	
	public int getrandomno(int min, int max) {
		Random random = new Random();
		return random.nextInt((max - min) + 1) + min;
	}
	
	
	public JsonNode getJsonValues(String jsonString) {

		ObjectMapper  objectMapper  =  new  ObjectMapper();
		
		JsonNode  Json  =  null;
		 
		if (jsonString != null) {  
		     try {        
		                Json  =  objectMapper.readTree(jsonString);    
		     }   
		     catch  (IOException  e)  {        
		                //e.printStackTrace();   
		     }
		}   
		else  {    
		     System.out.println("JSONString is null");
		}
				
		return Json;
	}
		
	

}
