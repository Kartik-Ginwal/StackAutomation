package com.mywizardaiops.stack.pageFactory;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.LocalFileDetector;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.mywizardaiops.utilitymthds.CSVFileWriter;
import com.mywizardaiops.utilitymthds.ExtentTests;
import com.mywizardaiops.utilitymthds.General_methods;
import com.mywizardaiops.utilitymthds.ListOfInstancesDataProviderClass;
import com.mywizardaiops.utilitymthds.stackCommonMethods;
import com.mywizardaiops.utilitymthds.utilitymethods;

public class StackCommonMethods_pagefactory extends stackCommonMethods {

	WebDriver driver;
	CSVFileWriter CSVWriter;
	ExtentReports extent;
	utilitymethods um;

	public StackCommonMethods_pagefactory(WebDriver driver, CSVFileWriter CSVWriter) {
		this.driver = driver;
		this.CSVWriter = CSVWriter;
		this.extent = ExtentTests.extent;
		PageFactory.initElements(driver, this);
		um = new utilitymethods();
	}

	@FindBy(xpath = "//table[@class='jexcel']/tbody/tr[1]/td[1]")
	WebElement Row1Cell1RightClick;

	@FindBy(xpath = "//a[text()=normalize-space('Insert a new row before')]")
	WebElement InsertRow;

	@FindBy(xpath = "//a[text()=normalize-space('Delete selected rows')]")
	WebElement DeleteRow;

	@FindBy(xpath = "//table[@class='jexcel']/tbody/tr")
	List<WebElement> NoofRows;

	@FindBy(xpath = "//button[@id='save']")
	WebElement Save;

	@FindBy(xpath = "//div[@class='alert alert-info info-message']//div[@class='message']")
	WebElement AlertMsg;

	@FindBy(xpath = "//h1[text()='Lookups']")
	WebElement LookupHeader;

	@FindBy(xpath = "//input[@placeholder='Filter by name']")
	WebElement LookupInputField;

	@FindBy(xpath = "//*[@id='table']/tbody/tr/td[1]/a")
	WebElement TopologyLookup;

	@FindBy(xpath = "//h2[@class='lookup-name']")
	WebElement LookupName;

	@FindBy(css = "#settings")
	WebElement SplunkSettingsNavBar;

	@FindBy(css = "a[data-entry='saved_searches']")
	WebElement SavedSearches;

	@FindBy(xpath = "//div/img[@alt='>']")
	WebElement accenturelogo;

	@FindBy(xpath = "//div[@id ='accenture-tech']")
	WebElement ExpandedAccentureTechCopyRight;

	@FindBy(xpath = "//h1[@class='section-title']")
	WebElement SearchesTitle;

	@FindBy(xpath = "//div[@data-name='ownerSearch']")
	WebElement Owner;

	@FindBy(xpath = "//div[@class='menu-options']/ul/li")
	WebElement All;

	@FindBy(xpath = "//div[@data-name='appSearch']")
	WebElement App;

	@FindBy(xpath = "//div[@id='overlay']")
	WebElement copyright;

	@FindBy(xpath = "//span[text()='Apps']")
	WebElement Apps;

	@FindBy(xpath = "//div[@id='acn-mw-topbar-actions-tools']")
	WebElement Tools;

	@FindBy(xpath = "//*[text()='Show apps']")
	WebElement ShowApps;

	@FindBy(xpath = "//a[@class='btn clear-filters-btn']")
	WebElement ClearFilters;

	@FindBy(xpath = "//a[text()='Show Settings']")
	WebElement ShowSettings;

	public void appVersionCheck(ExtentTest test, String browserName, String className, String deploymentType,
			String splunkVersion, String appVersion) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();

		String testMethodName = new Object() {
		}.getClass().getEnclosingMethod().getName();
		// Wait<WebDriver> wait = new WebDriverWait(driver, Duration.ofMinutes(1));

		sleep(5000);
		Actions a = new Actions(driver);
		WebElement SplSettings = driver
				.findElement(By.xpath("//div[contains(@id,'topbar')]//div[contains(@id,'splunkbar-btn-mode')]"));

		wait.until(ExpectedConditions.visibilityOf(SplSettings));
		sleep(5000);

		// Validate Splunk and Stack Version
		try {
			// if(className.equalsIgnoreCase("Infra360HostClusterOverview")) {

			a.moveToElement(SplSettings).click().build().perform();
			sleep(1000);

			WebElement Helpbtn = driver.findElement(By.xpath("//div[@id='header']//span[text()='Help']"));
			WebElement Aboutbtn = driver.findElement(By.xpath("//div[@id='header']//li/a[contains(text(),'About')]"));

			a.moveToElement(Helpbtn).click(Helpbtn).build().perform();
			sleep(1000);
			a.moveToElement(Aboutbtn).click(Aboutbtn).build().perform();
			sleep(3000);

			WebElement splkVersion = driver.findElement(By.xpath("//dd[@data-content='splunk-version']"));
			WebElement stackVersion = driver.findElement(By.xpath("//dd[@data-content='app-version']"));
			WebElement CloseHelp = driver.findElement(By.xpath("//div/a[@data-action='close-modal']"));
			// a.moveToElement(splkVersion).build().perform();
			String SplVersion = splkVersion.getText();
			sleep(1000);

			if (SplVersion.contains(splunkVersion)) {
				System.out.println(
						"[ Pass ]" + SplVersion + " Splunk Version is matching Expected value: " + splunkVersion);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "SplunkVersion", test,
						"Validate Splunk version", "Validate Splunk version", "Check Splunk Version from Help",
						"Splunk Version should be " + splunkVersion,
						SplVersion + " Splunk Version is matching Expected value: " + splunkVersion, "Pass", "Yes");
				getScreenshots(driver, browserName, className, testMethodName, "SplunkVersion", test);

			} else {
				System.out.println(
						"[ Fail ]" + SplVersion + " Splunk Version is not matching Expected value: " + splunkVersion);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "SplunkVersion", test,
						"Validate Splunk version", "Validate Splunk version", "Check Splunk Version from Help",
						"Splunk Version should be " + splunkVersion,
						SplVersion + " Splunk Version is not matching Expected value: " + splunkVersion, "Fail", "Yes");
				getScreenshots(driver, browserName, className, testMethodName, "SplunkVersion", test);
			}
			sleep(1000);
			a.moveToElement(stackVersion).build().perform();
			sleep(1000);
			String StackVer = stackVersion.getText();
			sleep(1000);

			if (StackVer.contains(appVersion)) {
				System.out.println("[ Pass ]" + StackVer + " Stack Version is matching Expected value: " + appVersion);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "StackVersion", test,
						"Validate Stack version", "Validate Stack version", "Check Stack Version from Help",
						"Stack Version should be " + appVersion,
						StackVer + " Stack Version is matching Expected value: " + appVersion, "Pass", "Yes");
				getScreenshots(driver, browserName, className, testMethodName, "StackVersion", test);

			} else {
				System.out.println(
						"[ Fail ]" + StackVer + " Stack Version is not matching Expected value: " + appVersion);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "StackVersionFail", test,
						"Validate Stack version", "Validate Stack version", "Check Stack Version from Help",
						"Stack Version should be " + appVersion,
						StackVer + " Stack Version is not matching Expected value: " + appVersion, "Fail", "Yes");
				getScreenshots(driver, browserName, className, testMethodName, "StackVersionFail", test);

			}

			sleep(1000);

			a.moveToElement(CloseHelp).click().build().perform();
			sleep(2000);

			// }

		} catch (Exception version) {
			System.out.println("[ Fail ] App version validation has been failed with Exception");
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "AppVersionFail", test,
					"Validate App version", "Validate App version", "Check App Version from Help",
					"App Version should be Splunk: " + splunkVersion + " Stack Version" + appVersion,
					"App version validation was failed with Exception", "Fail", "Yes");
			getScreenshots(driver, browserName, className, testMethodName, "AppVersionFail", test);

		}

	}

	public void verifySettings(ExtentTest test, String browserName, String className, String testMethodName) {
		// Verify Settings Button navigates to Splunk Settings NavBar
		// sleep(5000);
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		// ExtentTest test= extent.createTest("verifySettings");

		String time = um.timestamp();
		try {

			WebElement SplunkSettings = driver.findElement(By.xpath("//a[@title='Settings']"));
			// defineJSWebElement(test,driver, "/SW/SplunkSettings");
			wait.until(ExpectedConditions.visibilityOf(SplunkSettings));
			if (SplunkSettings.isDisplayed()) {
				SplunkSettings.click();
				getScreenshots(driver, browserName, className, testMethodName, "verifySettings" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "verifySettings" + time, test,
						"Splunk Settings NavBar on " + driver.getTitle(), "Splunk Settings NavBar",
						"Verify Splunk Settings Functionality on NavBar in " + driver.getTitle(),
						"Splunk Settings should be clickable.",
						"Splunk Settings button is clicked in " + driver.getTitle(), "Pass", "Yes");

			}

		} catch (Exception e) {
			// e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "verifySettings" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "verifySettings" + time, test,
					"Splunk Settings NavBar on " + driver.getTitle(), "Splunk Settings NavBar",

					"Verify Splunk Settings Functionality on NavBar in " + driver.getTitle(),
					"Splunk Settings should be clickable.",
					"Splunk Settings button is not clicked in " + driver.getTitle(), "Fail", "Yes");

		}
	}

	public void navigatetoSavedSearch(ExtentTest test, String browserName, String className, String testMethodName) {
		// ExtentTest test= extent.createTest("navigatetoSavedSearch");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();

		try {
			SavedSearches = driver.findElement(By.xpath("//a[text()='Searches, reports, and alerts']"));
			// defineJSWebElement(test,driver, "/SW/SearchesReportsLink");
			wait.until(ExpectedConditions.elementToBeClickable(SavedSearches));
			SavedSearches.click();
			pageload(driver);
			wait.until(ExpectedConditions.visibilityOf(SearchesTitle));
			wait.until(ExpectedConditions.textToBePresentInElement(SearchesTitle, "Searches, Reports, and Alerts"));
			getScreenshots(driver, browserName, className, testMethodName, "navigatetoSavedSearch" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "navigatetoSavedSearch" + time, test,
					"Navigate to Splunk Saved Searches Page", "Navigate to Splunk Saved Searches Page",
					"Verify Splunk Saved Searches Dashboard is navigated.",
					"Splunk Saved Searches Dashboard should be navigated.", driver.getTitle() + " is navigated.",
					"Info", "Yes");

		} catch (Exception e) {
			// e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "navigatetoSavedSearch" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "navigatetoSavedSearch" + time, test,
					"Navigate to Splunk Saved Searches Page", "Navigate to Splunk Saved Searches Page",

					"Verify Splunk Saved Searches Dashboard is navigated.",
					"Splunk Saved Searches Dashboard should be navigated.", driver.getTitle() + " is navigated.",
					"Fail", "Yes");

		}

	}

	public void checkownerstatus(ExtentTest test, String browserName, String className, String testMethodName) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		String TestScript = "Checking owner status for Searches";
		String time = um.timestamp();

		try {
			wait.until(ExpectedConditions.visibilityOf(SearchesTitle));
			wait.until(ExpectedConditions.elementToBeClickable(Owner));
			Owner.click();
			wait.until(ExpectedConditions.elementToBeClickable(All));
			All.click();
			wait.until(ExpectedConditions.elementToBeClickable(App));
			App.click();
			WebElement All = driver.findElement(By.xpath("(//span[text()='All'])[3]"));
			wait.until(ExpectedConditions.elementToBeClickable(All));
			All.click();
			sleep(5000);
			getScreenshots(driver, browserName, className, testMethodName, "checkownerstatus" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "checkownerstatus" + time, test,
					TestScript, TestScript, TestScript, "Verify if owner and App are selected as All",
					"Owner and App are slected as all", "Pass", "Yes");
		} catch (Exception e) {
			// e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "checkownerstatus" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "checkownerstatus" + time, test,
					TestScript, TestScript, TestScript, "Verify if owner and App are selected as All",
					"Owner and App are slected as all", "Pass", "Yes");

		}
	}

	@FindBy(xpath = "//input[@placeholder='filter']")
	WebElement FilterInput;

	public void RunSavedSearch(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String savedsearchname) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(50));
		String time = um.timestamp();

		try {
			Actions a = new Actions(driver);
			wait.until(ExpectedConditions.visibilityOf(FilterInput));
			FilterInput.click();
			FilterInput.clear();
			a.click(FilterInput).sendKeys(savedsearchname).sendKeys(Keys.ENTER).build().perform();
			// FilterInput.sendKeys(savedsearchname);
			sleep(10000);
			WebElement Search = driver.findElement(By.xpath("//a[text()='" + savedsearchname + "']"));//// a[text()='acn_stackcommon_search_mt-system-lookup_topology-technical-detail_001']
			wait.until(ExpectedConditions.visibilityOf(Search));
			WebElement Run = driver
					.findElement(By.xpath("//a[text()='" + savedsearchname + "']//ancestor::tr/td//a[text()='Run ']"));
			wait.until(ExpectedConditions.visibilityOf(Run));
			Run.click();
			WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofMinutes(2));
			sleep(100000);

			openchildWindow(test, driver, CSVWriter, browserName, className, testMethodName, TestScript, 0, 1);
			getScreenshots(driver, browserName, className, testMethodName, "RunSavedSearch" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "RunSavedSearch" + time, test, TestScript,
					TestScript, TestScript, "Verify Run saved search", "Saved search should run", "Pass", "Yes");

		} catch (Exception e) {
			getScreenshots(driver, browserName, className, testMethodName, "RunSavedSearch" + time, test);

			CSVWriter.ExtentReporting(browserName, className, testMethodName, "RunSavedSearch" + time, test, TestScript,
					TestScript, TestScript, "Verify Run saved search", "Saved search did not run", "Fail", "Yes");

		}
	}

	public Boolean NavigatetoDashboard(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String category, String app, String dashboard) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Actions act = new Actions(driver);
		Boolean Status = false;
		try {
			/*
			 * wait.until(ExpectedConditions.visibilityOf(Apps)); Apps.click(); sleep(5000);
			 * WebElement App = driver.findElement(By.
			 * xpath("//span[text()='GenWizard Stack Monitoring Suite']"));
			 * wait.until(ExpectedConditions.visibilityOf(App)); if(App.isDisplayed()) {
			 * String AppName= App.getText(); App.click(); pageload(driver);
			 * getScreenshots(driver, browserName, className, testMethodName,
			 * "NavigatetoDashboard"+time,test); CSVWriter.ExtentReporting(browserName,
			 * className, testMethodName,"NavigatetoDashboard"+time, test, TestScript,
			 * TestScript, "Validate Navigation to Stack HomePage",
			 * "Stack HomePage should be navigated", AppName+" is  navigated",
			 * "Pass","Yes");
			 */

			try {
				sleep(5000);
				WebElement Confpopup = driver.findElement(By.xpath("//div[@class='conf_popup_body']"));
				if (Confpopup.isDisplayed()) {
					WebElement Confagree = driver.findElement(By.xpath("//div[@class='conf_popup_agree_button']"));
					wait.until(ExpectedConditions.visibilityOf(Confagree));
					Confagree.click();
				}
			} catch (Exception e) {

			}
			// driver.navigate().refresh();
			sleep(5000);
			wait.until(ExpectedConditions.visibilityOf(Tools));
			act.moveToElement(Tools).click(Tools).build().perform();
			if (!ShowApps.isDisplayed()) {
				Tools.click();
			}
			// sleep(2000);
			wait.until(ExpectedConditions.elementToBeClickable(ShowApps));
			// act.moveToElement(Tools).click(Tools).build().perform();
			act.moveToElement(ShowApps).click(ShowApps).build().perform();

			sleep(5000);
			// WebElement CategoryName = driver.findElement(By.xpath("//span[text()='" +
			// category + "']")); // "INFRA"
			WebElement CategoryName = driver.findElement(By.xpath("(//span[text()='" + category + "'])[last()]"));
			wait.until(ExpectedConditions.visibilityOf(CategoryName));

			act.moveToElement(CategoryName).click(CategoryName).build().perform();
			sleep(3000);
			if (app.contains("Health Check")) {
				WebElement ApplicationName = driver.findElement(By.xpath(
						"//div[@class='navbar_menu_items navbar_item_selected']//ul/li//a[text()='" + app + "']"));// INFRA360
																													// HOST
				wait.until(ExpectedConditions.visibilityOf(ApplicationName));
				sleep(1000);
				act.moveToElement(ApplicationName).click(ApplicationName).build().perform();
			} else {
				WebElement ApplicationName = driver.findElement(By.xpath("//*[text()='" + app + "']"));// INFRA360 HOST
				wait.until(ExpectedConditions.visibilityOf(ApplicationName));
				sleep(2000);
				act.moveToElement(ApplicationName).click(ApplicationName).build().perform();
			}
			WebElement DashboardName = driver.findElement(By.xpath("//*[text()='" + dashboard + "']"));// INFRA360 HOST
																										// Overview
			wait.until(ExpectedConditions.visibilityOf(DashboardName));
			sleep(2000);
			act.moveToElement(DashboardName).click(DashboardName).build().perform();
			pageload(driver);
			sleep(5000);
			wait.until(ExpectedConditions.titleContains(dashboard));
			Status = true;
			getScreenshots(driver, browserName, className, testMethodName, "NavigatetoDashboard" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "NavigatetoDashboard" + time, test,
					TestScript, TestScript, "Validate Navigation to " + dashboard, dashboard + " should be navigated",
					driver.getTitle() + " is  navigated", "Pass", "Yes");
			driver.navigate().refresh();
			sleep(10000);

		}
		/*
		 * else { Status = false; CSVWriter.ExtentReporting(browserName, className,
		 * testMethodName,"NavigatetoDashboardFail"+time, test, TestScript, TestScript,
		 * "Validate Navigation to Stack HomePage",
		 * "Stack HomePage should be navigated", "Stack HomePage is not navigated",
		 * "Fail","Yes"); getScreenshots(driver, browserName, className, testMethodName,
		 * "NavigatetoDashboardFail"+time,test); }
		 */

		catch (Exception e) {
			e.printStackTrace();
			Status = false;
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "NavigatetoDashboardFail" + time, test,
					TestScript, TestScript, "Validate Navigation to Stack HomePage",
					"Stack HomePage should be navigated", "Stack HomePage is not navigated", "Fail", "Yes");
			getScreenshots(driver, browserName, className, testMethodName, "NavigatetoDashboardFail" + time, test);
		}
		return Status;
	}

	public Boolean NavigatetoSubDashboard(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String category, String app, String dashboard, String Subdashboard) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Actions act = new Actions(driver);
		Boolean Status = false;
		try {

			sleep(10000);
			WebElement Confpopup = driver.findElement(By.xpath("//div[@class='conf_popup_body']"));
			if (Confpopup.isDisplayed()) {
				WebElement Confagree = driver.findElement(By.xpath("//div[@class='conf_popup_agree_button']"));
				wait.until(ExpectedConditions.visibilityOf(Confagree));
				Confagree.click();
			}
			// driver.navigate().refresh();
			sleep(5000);
			wait.until(ExpectedConditions.visibilityOf(Tools));
			act.moveToElement(Tools).click(Tools).build().perform();
			if (!ShowApps.isDisplayed()) {
				Tools.click();
			}
			sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(ShowApps));
			act.moveToElement(ShowApps).click(ShowApps).build().perform();
			sleep(5000);
			WebElement CategoryName = driver.findElement(By.xpath("//span[text()='" + category + "']")); // "INFRA"
			wait.until(ExpectedConditions.visibilityOf(CategoryName));
			sleep(5000);
			act.moveToElement(CategoryName).click(CategoryName).build().perform();
			WebElement ApplicationName = driver.findElement(By.xpath("//*[text()='" + app + "']"));// INFRA360 HOST
			wait.until(ExpectedConditions.visibilityOf(ApplicationName));
			sleep(5000);
			act.moveToElement(ApplicationName).click(ApplicationName).build().perform();
			WebElement DashboardName = driver.findElement(By.xpath("//*[text()='" + dashboard + "']"));// INFRA360 HOST
																										// Overview
			wait.until(ExpectedConditions.visibilityOf(DashboardName));
			sleep(5000);
			act.moveToElement(DashboardName).click(DashboardName).build().perform();
			WebElement SubDashboardName = driver.findElement(By.xpath("//*[text()='" + Subdashboard + "']"));// INFRA360
																												// HOST
																												// Overview
			wait.until(ExpectedConditions.visibilityOf(SubDashboardName));
			sleep(5000);
			act.moveToElement(SubDashboardName).click(SubDashboardName).build().perform();
			pageload(driver);
			sleep(10000);
			wait.until(ExpectedConditions.titleContains(Subdashboard));
			Status = true;
			getScreenshots(driver, browserName, className, testMethodName, "NavigatetoDashboard" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "NavigatetoDashboard" + time, test,
					TestScript, TestScript, "Validate Navigation to " + dashboard, dashboard + " should be navigated",
					driver.getTitle() + " is  navigated", "Pass", "Yes");
			sleep(10000);

			if (!Status) {
				Status = false;
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "NavigatetoDashboardFail" + time,
						test, TestScript, TestScript, "Validate Navigation to Stack HomePage",
						"Stack HomePage should be navigated", "Stack HomePage is not navigated", "Fail", "Yes");
				getScreenshots(driver, browserName, className, testMethodName, "NavigatetoDashboardFail" + time, test);
			}
		}

		catch (Exception e) {
			Status = false;
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "NavigatetoDashboardFail" + time, test,
					TestScript, TestScript, "Validate Navigation to Stack HomePage",
					"Stack HomePage should be navigated", "Stack HomePage is not navigated", "Fail", "Yes");
			getScreenshots(driver, browserName, className, testMethodName, "NavigatetoDashboardFail" + time, test);
		}
		return Status;
	}

	public Boolean NavigatetoDashboardwith2navigations(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String category, String app) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Actions act = new Actions(driver);
		Boolean Status = false;
		try {
			sleep(10000);
			WebElement Confpopup = driver.findElement(By.xpath("//div[@class='conf_popup_body']"));
			if (Confpopup.isDisplayed()) {
				WebElement Confagree = driver.findElement(By.xpath("//div[@class='conf_popup_agree_button']"));
				wait.until(ExpectedConditions.visibilityOf(Confagree));
				Confagree.click();
			}

			// driver.navigate().refresh();
			sleep(5000);
			wait.until(ExpectedConditions.visibilityOf(Tools));
			act.moveToElement(Tools).click(Tools).build().perform();
			if (!ShowApps.isDisplayed()) {
				Tools.click();
			}
			sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(ShowApps));
			act.moveToElement(ShowApps).click(ShowApps).build().perform();
			sleep(5000);
			WebElement CategoryName = driver.findElement(By.xpath("//span[text()='" + category + "']")); // "INFRA"
			wait.until(ExpectedConditions.visibilityOf(CategoryName));
			sleep(5000);
			act.moveToElement(CategoryName).click(CategoryName).build().perform();
			WebElement ApplicationName = driver.findElement(By.xpath("//*[text()='" + app + "']"));// INFRA360 HOST
			wait.until(ExpectedConditions.visibilityOf(ApplicationName));
			sleep(5000);
			act.moveToElement(ApplicationName).click(ApplicationName).build().perform();
			pageload(driver);
			sleep(10000);
			wait.until(ExpectedConditions.titleContains(app));
			Status = true;
			getScreenshots(driver, browserName, className, testMethodName, "NavigatetoDashboard" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "NavigatetoDashboard" + time, test,
					TestScript, TestScript, "Validate Navigation to " + app, app + " should be navigated",
					driver.getTitle() + " is  navigated", "Pass", "Yes");
			sleep(10000);

			if (!Status) {
				Status = false;
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "NavigatetoDashboardFail" + time,
						test, TestScript, TestScript, "Validate Navigation to Stack HomePage",
						"Stack HomePage should be navigated", "Stack HomePage is not navigated", "Fail", "Yes");
				getScreenshots(driver, browserName, className, testMethodName, "NavigatetoDashboardFail" + time, test);
			}
		}

		catch (Exception e) {
			Status = false;
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "NavigatetoDashboardFail" + time, test,
					TestScript, TestScript, "Validate Navigation to Stack HomePage",
					"Stack HomePage should be navigated", "Stack HomePage is not navigated", "Fail", "Yes");
			getScreenshots(driver, browserName, className, testMethodName, "NavigatetoDashboardFail" + time, test);
		}
		return Status;
	}

	public void NavigatetoSplunkHomePage(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Actions act = new Actions(driver);

		try {

			wait.until(ExpectedConditions.visibilityOf(Apps));
			Apps.click();
			WebElement App = driver.findElement(By.xpath("//a[@aria-label='splunk logo home']"));
			wait.until(ExpectedConditions.visibilityOf(App));
			if (App.isDisplayed()) {
				String AppName = App.getText();
				App.click();
				pageload(driver);
				getScreenshots(driver, browserName, className, testMethodName, "Navigatetosplunk" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "Navigatetosplunk" + time, test,
						TestScript, TestScript, "Validate Navigation to SearchAndReporting",
						"SearchAndReporting should be navigated", AppName + " is  navigated", "Pass", "Yes");
			} else {

				CSVWriter.ExtentReporting(browserName, className, testMethodName, "Navigatetosplunk" + time, test,
						TestScript, TestScript, "Validate Navigation to SearchAndReporting",
						"SearchAndReporting should be navigated", "SearchAndReporting is not navigated", "Fail", "Yes");
				getScreenshots(driver, browserName, className, testMethodName, "Navigatetosplunk" + time, test);
			}

		} catch (Exception e) {

			CSVWriter.ExtentReporting(browserName, className, testMethodName, "Navigatetosplunkfail" + time, test,
					TestScript, TestScript, "Validate Navigation to SearchAndReporting",
					"SearchAndReporting should be navigated", "SearchAndReporting is not navigated", "Fail", "Yes");
			getScreenshots(driver, browserName, className, testMethodName, "Navigatetosplunkfail" + time, test);
		}

	}

	@FindBy(xpath = "//div[@data-test='menu']")
	WebElement List;

	public void SelectOffline(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String Offline, String offlineoption, String Key) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Boolean status = false;

		Actions act = new Actions(driver);

		try {

			wait.until(ExpectedConditions.visibilityOf(Tools));
			Tools.click();
			sleep(2000);

			WebElement offline = driver.findElement(By.xpath("//div[@id='online_filter_input']//*[(text()='All')]"));
			wait.until(ExpectedConditions.visibilityOf(offline));
			offline.click();
			sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(List));

			List<WebElement> listofoptions = driver.findElements(By.xpath("//div[@data-test='menu']/button"));
			for (int i = 1; i <= listofoptions.size(); i++) {
				WebElement listValues = driver.findElement(By.xpath("//div[@data-test='menu']/button[" + i + "]"));
				if (listValues.getText().contains(offlineoption)) {
					status = true;
					listValues.click();
					getScreenshots(driver, browserName, className, testMethodName, "SelectOfflineoption" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectOfflineoption" + time,
							test, TestScript, TestScript, "Validate if " + offline + " is  selected",
							offline + " should be  selected", offline + "  is  selected", "Pass", "Yes");
					break;
				}

			}
			if (!status) {
				getScreenshots(driver, browserName, className, testMethodName, "SelectOfflineoptionnFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectOfflineoptionFail" + time,
						test, TestScript, TestScript, offline + " should be  selected", offline + "  is  selected",
						offline + "  is not selected", "Fail", "Yes");

			}

		} catch (Exception e) {
			e.printStackTrace();
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "OfflineFail" + time, test, TestScript,
					TestScript, Offline + "  should be  selected", Offline + "  is  selected",
					Offline + "  is not selected", "Fail", "Yes");
			getScreenshots(driver, browserName, className, testMethodName, "OfflineFail" + time, test);

		}

	}

	public void barChartDisplayCheck(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String panelName) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();

		try {
			WebElement panelNameWebElement = driver.findElement(By.xpath("//div[text() = '" + panelName + "']"));
			WebElement panelBarGraphWebElement = driver
					.findElement(By.xpath("//div[text() = '" + panelName + "']/..//div[2]"));

			Thread.sleep(2000);

			if (panelNameWebElement.isDisplayed()) {

				String panelNameRetrieved = panelNameWebElement.getText();

				System.out.println("The panel name retrived is = " + panelNameRetrieved);

				// CSVWriter.ExtentReporting(browserName, className,
				// testMethodName,"barChartDisplayCheck"+time, test, TestScript, TestScript,
				// "Validate if "+panelName+" is displayed", panelName+ " should be displayed",
				// panelNameRetrieved+ " is displayed", "Pass","No");

				if (panelBarGraphWebElement.isDisplayed()) {

					System.out.println("The bar graph for the panel  " + panelName + " is displayed.");
					// CSVWriter.ExtentReporting(browserName, className,
					// testMethodName,"barChartDisplayCheck"+time, test, TestScript, TestScript,
					// "Validate if "+panelName+" is displayed", panelName+ " should be displayed",
					// panelNameRetrieved+ " is displayed", "Pass","No");

				} else {

					System.out.println("The bar graph for the panel  " + panelName + " is not displayed.");
					getScreenshots(driver, browserName, className, testMethodName, "barChartDisplayCheckFail" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "barChartDisplayCheckFail" + time,
							test, TestScript, TestScript, "Validate if " + panelName + " is  displayed",
							panelName + " should be  displayed", panelName + "  is  not displayed", "Fail", "Yes");

				}

			} else {

				System.out.println("The panel is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName, "barChartDisplayCheckFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "barChartDisplayCheckFail" + time,
						test, TestScript, TestScript, "Validate if " + panelName + " is  displayed",
						panelName + " should be  displayed", panelName + "  is not displayed", "Fail", "Yes");

			}
			getScreenshots(driver, browserName, className, testMethodName, "barChartDisplayCheck" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "barChartDisplayCheck" + time, test,
					TestScript, TestScript, "Validate if Bar Graph WebElements are  displayed",
					"Bar Graph WebElements should be  displayed", panelName + " - Bar Graph WebElement is  displayed",
					"Pass", "Yes");
			Thread.sleep(2000);

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "barChartFailCheck" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "barChartFailCheck" + time, test,
					TestScript, TestScript, "Validate if Bar Graph WebElements are  displayed",
					"Bar Graph WebElements should be  displayed", "Bar Graph WebElements are not displayed", "Fail",
					"Yes");

		}
	}

	public void barChartDisplayElementSelection(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String panelName, String Status) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			WebElement panelWebElement = driver.findElement(By.xpath("//div[text() = '" + panelName
					+ "']/..//div[2]//div[@class='gauge_chart_item gauge_chart_" + Status + "']"));

			Thread.sleep(2000);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", panelWebElement);

			if (panelWebElement.isDisplayed()) {
				panelWebElement.click();
				WebElement SummaryStatusValue = driver.findElement(By.xpath("//div[@id='ci_label']/span"));
				String StatusVal = SummaryStatusValue.getText();
				System.out.println(StatusVal);
				System.out.println(Status);
				if (StatusVal.equalsIgnoreCase(Status)) {
					getScreenshots(driver, browserName, className, testMethodName,
							"barChartDisplayElementSelection" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"barChartDisplayElementSelection" + time, test, TestScript, TestScript,
							"Validate if " + Status + " Value of " + panelName + " panel is selected",
							Status + " value of " + panelName + " should be  selected",
							Status + " value of " + panelName + "  is  displayed", "Pass", "Yes");

				} else {
					getScreenshots(driver, browserName, className, testMethodName,
							"barChartDisplayElementSelectionFail" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"barChartDisplayElementSelectionFail" + time, test, TestScript, TestScript,
							"Validate if " + Status + " Value of " + panelName + " panel is selected",
							Status + " value of " + panelName + " should be  selected",
							Status + " value of " + panelName + "  is  not displayed", "Fail", "Yes");

				}

			} else {

				System.out.println("The panel is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName,
						"barChartDisplayElementSelectionFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"barChartDisplayElementSelectionFail" + time, test, TestScript, TestScript,
						"Validate if " + panelName + " is  displayed", panelName + " should be  displayed",
						panelName + "  is not displayed", "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "barChartDisplayElementSelectionFail" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"barChartDisplayElementSelectionFail" + time, test, TestScript, TestScript,
					"Validate if " + panelName + " is  displayed", panelName + " should be  displayed",
					panelName + "  is not displayed", "Fail", "Yes");

		}
	}

	public void OverviewStatusVolElementSelection(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String Status) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		try {
			WebElement StatusButton = driver
					.findElement(By.xpath("//div[@class = 'overall_status_icon overall_" + Status + "_icon']"));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", StatusButton);

			wait.until(ExpectedConditions.visibilityOf(StatusButton));
			if (StatusButton.isDisplayed()) {
				StatusButton.click();
				sleep(3000);
				WebElement SummaryStatusValue = driver.findElement(By.xpath("//div[@id='ci_label']/span"));
				String StatusVal = SummaryStatusValue.getText();
				System.out.println(StatusVal);
				System.out.println(Status);
				if (Status.equalsIgnoreCase("total")) {
					if (StatusVal.equalsIgnoreCase("All")) {
						getScreenshots(driver, browserName, className, testMethodName,
								"OverviewStatusVolElementSelection" + time, test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName,
								"OverviewStatusVolElementSelection" + time, test, TestScript, TestScript,
								"Validate if " + Status + " Count Filter is selected", Status + " should be  selected",
								Status + " is  selected", "Pass", "Yes");

					} else {
						getScreenshots(driver, browserName, className, testMethodName,
								"OverviewStatusVolElementSelectionFail" + time, test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName,
								"OverviewStatusVolElementSelectionFail" + time, test, TestScript, TestScript,
								"Validate if " + Status + " Count Filter is selected", Status + " should be  selected",
								Status + " is not selected", "Fail", "Yes");

					}
				} else {
					if (Status.equalsIgnoreCase(StatusVal)) {
						getScreenshots(driver, browserName, className, testMethodName,
								"OverviewStatusVolElementSelection" + time, test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName,
								"OverviewStatusVolElementSelection" + time, test, TestScript, TestScript,
								"Validate if " + Status + " Count Filter is selected", Status + " should be  selected",
								Status + " is  selected", "Pass", "Yes");

					} else {
						getScreenshots(driver, browserName, className, testMethodName,
								"OverviewStatusVolElementSelectionFail" + time, test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName,
								"OverviewStatusVolElementSelectionFail" + time, test, TestScript, TestScript,
								"Validate if " + Status + " Count Filter is selected", Status + " should be  selected",
								Status + " is not selected", "Fail", "Yes");

					}
				}

			} else {

				System.out.println("The panel is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName,
						"OverviewStatusVolElementSelectionFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"OverviewStatusVolElementSelectionFail" + time, test, TestScript, TestScript,
						"Validate if " + Status + " Count Filter is selected", Status + " should be  selected",
						Status + " is not selected", "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName,
					"OverviewStatusVolElementSelectionFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"OverviewStatusVolElementSelectionFail" + time, test, TestScript, TestScript,
					"Validate if " + Status + " Count Filter is selected", Status + " should be  selected",
					Status + " is not selected", "Fail", "Yes");

		}

	}

	public Boolean clickAnyIconElement(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, WebElement OverviewVolumeButton) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Boolean Status = false;
		try {
			// div[@class='overall_status_icon overall_warning_icon']
			// Thread.sleep(10000);
			List<WebElement> CountOfStatus = driver.findElements(By.xpath("//div[@class='overall_status_count']"));
			int size = CountOfStatus.size();
			for (int a = 0; a < size; a++) {
				int count = Integer.parseInt(CountOfStatus.get(a).getText());
				System.out.println("The value is " + CountOfStatus.get(a).getText() + " at the index " + a);
				if (count > 0) {

					int xpathindex = a + 1;
					System.out
							.println("(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[1]");
					String ClassOfIconTobeclicked = driver
							.findElement(By.xpath(
									"(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[1]"))
							.getAttribute("class").toString();
					System.out.println("Status volume of is" + ClassOfIconTobeclicked + " greater than 0");
					String StatusOfIconTobeclicked = driver
							.findElement(By.xpath(
									"(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[3]"))
							.getText();
					System.out.println(StatusOfIconTobeclicked + " is to clicked");
					// clickSuccessIconElement( test, browserName, className, testMethodName,
					// TestScript, ClassOfIconTobeclicked ); {
					System.out.println(ClassOfIconTobeclicked);
					try {
						OverviewVolumeButton = driver
								.findElement(By.xpath("//div[@class = '" + ClassOfIconTobeclicked + "']"));
						wait.until(ExpectedConditions.elementToBeClickable(OverviewVolumeButton));
						OverviewVolumeButton.click();
						Thread.sleep(10000);
					} catch (Exception e) {

					}
					System.out.println("Click " + StatusOfIconTobeclicked + " icon");
					getScreenshots(driver, browserName, className, testMethodName, "IconClick" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClick" + time, test,
							TestScript, TestScript,
							"Validate if " + StatusOfIconTobeclicked + " icon is displayed and clicked",
							StatusOfIconTobeclicked + " icon should be  clicked",
							StatusOfIconTobeclicked + " icon is clicked", "Pass", "Yes");
					Status = true;
					break;
				}

			}
			if (!Status) {
				getScreenshots(driver, browserName, className, testMethodName, "IconClickNoData" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClickNoData" + time, test,
						TestScript, TestScript,
						"Validate if data for any of the overview status is >0  and click on its icon",
						"Atleast one data for any of the overview status should be >0  and its icon should be  clicked",
						"All icons have <0 value for overview status - No data present", "Info", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "IconClickFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClickFail" + time, test, TestScript,
					TestScript, "Validate if data for any of the overview status is >0  and click on its icon",
					"Atleast one data for any of the overview status should be >0  and its icon should be  clicked",
					" No data present to click on overview status icons", "Fail", "Yes");

		}
		return Status;
	}

	public Boolean clickAnySpecificElement(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String OverviewStatusVol) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Boolean Status = false;
		try {
			// div[@class='overall_status_icon overall_warning_icon']
			// Thread.sleep(10000);
			List<WebElement> CountOfStatus = driver.findElements(By.xpath("//div[@class='overall_status_count']"));
			int size = CountOfStatus.size();
			for (int a = 0; a < size; a++) {
				int count = Integer.parseInt(CountOfStatus.get(a).getText());
				System.out.println("The value is " + CountOfStatus.get(a).getText() + " at the index " + a);
				if (count > 0) {

					int xpathindex = a + 1;
					System.out
							.println("(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[1]");
					String ClassOfIconTobeclicked = driver
							.findElement(By.xpath(
									"(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[1]"))
							.getAttribute("class").toString();
					System.out.println("Status volume of is" + ClassOfIconTobeclicked + " greater than 0");
					String StatusOfIconTobeclicked = driver
							.findElement(By.xpath(
									"(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[3]"))
							.getText();
					System.out.println(StatusOfIconTobeclicked + " is to clicked");
					// clickSuccessIconElement( test, browserName, className, testMethodName,
					// TestScript, ClassOfIconTobeclicked ); {
					System.out.println(ClassOfIconTobeclicked);
					try {
						WebElement OverviewVolumeButton = driver.findElement(By
								.xpath("//div[@class = 'overall_status_icon overall_" + OverviewStatusVol + "_icon']"));
						wait.until(ExpectedConditions.elementToBeClickable(OverviewVolumeButton));
						OverviewVolumeButton.click();
						Thread.sleep(10000);
					} catch (Exception e) {

					}
					System.out.println("Click " + StatusOfIconTobeclicked + " icon");
					getScreenshots(driver, browserName, className, testMethodName, "IconClick" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClick" + time, test,
							TestScript, TestScript,
							"Validate if " + StatusOfIconTobeclicked + " icon is displayed and clicked",
							StatusOfIconTobeclicked + " icon should be  clicked",
							StatusOfIconTobeclicked + " icon is clicked", "Pass", "Yes");
					Status = true;
					break;
				}

			}
			if (!Status) {
				getScreenshots(driver, browserName, className, testMethodName, "IconClickNoData" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClickNoData" + time, test,
						TestScript, TestScript,
						"Validate if data for any of the overview status is >0  and click on its icon",
						"Atleast one data for any of the overview status should be >0  and its icon should be  clicked",
						"All icons have <0 value for overview status - No data present", "Info", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "IconClickFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClickFail" + time, test, TestScript,
					TestScript, "Validate if data for any of the overview status is >0  and click on its icon",
					"Atleast one data for any of the overview status should be >0  and its icon should be  clicked",
					" No data present to click on overview status icons", "Fail", "Yes");

		}
		return Status;
	}

	public void moduleDataDisplayCheck(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String moduleName, int modulevalue) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();

		try {
			// sleep(10000);

			// wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("(//div[text()
			// = '" + moduleName + "'])[1]/..//div[2]")));
			WebElement moduleWebElement = driver
					.findElement(By.xpath("(//div[text() = '" + moduleName + "'])[1]/..//div[2]"));

			if (moduleWebElement.isDisplayed()) {

				String moduleValueRetrieved = moduleWebElement.getText();

				System.out.println("The module " + moduleName + " value retrived is = " + moduleValueRetrieved);
				// CSVWriter.ExtentReporting(browserName, className,
				// testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
				// "Validate if "+moduleName+" is displayed", moduleName+" should be displayed",
				// moduleName+" is displayed", "Pass","No");

				int moduleValueToBeValidated = Integer.valueOf(moduleValueRetrieved);

				if (moduleValueToBeValidated == modulevalue) {

					System.out.println("The module " + moduleName + " value validation is passed and the value is = "
							+ moduleValueToBeValidated);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"moduleDataDisplayValueCheck" + time, test, TestScript, TestScript,
							"Validate if " + moduleName + " value is " + modulevalue,
							moduleName + " value should be " + modulevalue,
							moduleName + " value is " + moduleValueToBeValidated, "Pass", "No");

				} else {

					System.out.println("The module " + moduleName + " value validation is failed and the value is = "
							+ moduleValueToBeValidated);
					getScreenshots(driver, browserName, className, testMethodName,
							"moduleDataDisplayValueCheckFail" + time, test);
					CSVWriter
							.ExtentReporting(browserName, className, testMethodName,
									"moduleDataDisplayValueCheckFail" + time, test, TestScript, TestScript,
									"Validate if " + moduleName + " value is " + modulevalue,
									moduleName + " value should be " + modulevalue, "Expected Value: " + modulevalue
											+ " " + moduleName + " value is " + moduleValueToBeValidated,
									"Fail", "Yes");

				}

			} else {

				System.out.println("The module element is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckFail" + time,
						test, TestScript, TestScript, "Validate if " + moduleName + " is displayed",
						moduleName + " should be  displayed", moduleName + " is not displayed", "Fail", "Yes");

			}

			// Thread.sleep(2000);
			getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test,
					TestScript, TestScript, "Validate if moduleNames are displayed",
					moduleName + " - moduleName should be  displayed",
					moduleName + " - module is displayed with Expected value:" + modulevalue, "Pass", "Yes");
			/*
			 * String panelNameRetrieved =
			 * driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2")).getText()
			 * ;
			 * 
			 * System.out.println(" the panel name retrieve is " + panelNameRetrieved);
			 */
		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test, TestScript, TestScript, "Validate if moduleNames are displayed",
					"moduleNames should be  displayed", "moduleNames are not displayed", "Fail", "Yes");

		}
	}

	public void panelToValidate(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, WebElement panelNameElement, WebElement panelTableElement,
			String entryToClickInTableStatus, int rowelement, int lightboxelement, String ExpectedVal, String Status) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;

			Actions a = new Actions(driver);
			try {

				// Thread.sleep(2000);
				// If else by RANJITH.. before else content alone was there
				if (panelNameElement == null) {
					String panelNameRetrieved = "SUMMARY";
					if (panelTableElement.isDisplayed()) {

						String msg = panelTableElement.getText();
						// System.out.println(msg);
						if (msg.contains("No results") || (msg.contains("Regex"))) {

							System.out.println(
									"The table graph for the panel  " + panelNameRetrieved + " is not displayed.");
							getScreenshots(driver, browserName, className, testMethodName, "PanelTableFail" + time,
									test);
							CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelTableFail" + time,
									test, TestScript, TestScript, "Validate if panel Table Element is displayed",
									"Table for Panel should be  displayed", "Table for panel is not displayed", "Fail",
									"Yes");

						} else {
							System.out.println("The table for the panel  " + panelNameRetrieved + " is displayed.");
							getScreenshots(driver, browserName, className, testMethodName, "PanelTable" + time, test);
							CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelTable" + time, test,
									TestScript, TestScript, "Validate if panel Table Element is displayed",
									"Table for Panel should be  displayed",
									"Table for " + panelNameRetrieved + " panel is displayed", "Pass", "Yes");

							Thread.sleep(2000);

							if (entryToClickInTableStatus.equalsIgnoreCase("No")) {

								System.out.println("the click inside the table to be ignored.");

							} else {

								WebElement elementToClickInRow = driver.findElement(
										By.xpath(entryToClickInTableStatus + "//tbody//tr[" + rowelement + "]/td/a"));

								elementToClickInRow.click();
								Thread.sleep(10000);
								js.executeScript("arguments[0].scrollIntoView({block:'center'});", elementToClickInRow);
								System.out.println("The value in the row is clicked");

								System.out.println("The cell text is ++++ " + elementToClickInRow.getText());

								String elementToClickInRowText = elementToClickInRow.getText();
								getScreenshots(driver, browserName, className, testMethodName,
										"PanelElementHost" + time, test);
								CSVWriter.ExtentReporting(browserName, className, testMethodName,
										"PanelElementHost" + time, test, TestScript, TestScript,
										"Validate if host name is clickable", "Host should be  clickable",
										"Host is clicked", "Pass", "No");

								//

								WebElement secondElementToClickInRow = driver
										.findElement(By.xpath(entryToClickInTableStatus + "//tbody//tr[" + rowelement
												+ "]/td[" + lightboxelement + "]/a"));
								wait.until(ExpectedConditions.visibilityOf(secondElementToClickInRow));
								String ElementVal = secondElementToClickInRow.getText();

								// Ranjith if (ElementVal.equalsIgnoreCase(ExpectedVal)) {
								if (ElementVal.equalsIgnoreCase(ExpectedVal) || ElementVal.contains(ExpectedVal)) {
									CSVWriter.ExtentReporting(browserName, className, testMethodName,
											"MetricValue" + time, test, TestScript, TestScript,
											"Validate if Metric value is " + ExpectedVal,
											"Metric value should be  " + ExpectedVal,
											"Expected Metric Value: " + ExpectedVal + " Displayed value: " + ElementVal,
											"Pass", "No");

									WebElement MetricStatus = driver.findElement(By.xpath(entryToClickInTableStatus
											+ "//tbody//tr[" + rowelement + "]/td[" + lightboxelement + "]/i"));
									String MetricStatusVal = MetricStatus.getAttribute("class");
									if (MetricStatusVal.contains(Status)) {
										getScreenshots(driver, browserName, className, testMethodName,
												"MetricStatus" + time, test);
										CSVWriter.ExtentReporting(browserName, className, testMethodName,
												"MetricStatus" + time, test, TestScript, TestScript,
												"Validate if Metric Status is " + Status,
												"Metric Status should be  " + Status, "Expected Metric Status: "
														+ Status + " Displayed Status: " + MetricStatusVal,
												"Pass", "Yes");

									} else {
										getScreenshots(driver, browserName, className, testMethodName,
												"MetricStatusFail" + time, test);
										CSVWriter.ExtentReporting(browserName, className, testMethodName,
												"MetricStatusFail" + time, test, TestScript, TestScript,
												"Validate if Metric Status is " + Status,
												"Metric Status should be  " + Status, "Expected Metric Status: "
														+ Status + " Displayed Status: " + MetricStatusVal,
												"Fail", "Yes");

									}

									secondElementToClickInRow.click();

									System.out.println("The value in the row is clicked");

									Thread.sleep(5000);
									/*
									 * 
									 * WebElement elementInNewPopUp = driver.findElement(
									 * By.xpath("//h3[contains(text(),'" + elementToClickInRowText + "')]")); //
									 * *[@class='highcharts-series-group']
									 * 
									 * if (elementInNewPopUp.isDisplayed()) {
									 * 
									 * System.out.println("The panel is displayed.");
									 * 
									 * getScreenshots(driver, browserName, className, testMethodName, "LightBox" +
									 * time, test); CSVWriter.ExtentReporting(browserName, className,
									 * testMethodName, "LightBox" + time, test, TestScript, TestScript,
									 * "Validate if LightBox is displayed", "LightBox should be  displayed",
									 * "LightBox is displayed", "Pass", "Yes");
									 * 
									 * } else {
									 * 
									 * System.out.println("The panel is not displayed."); getScreenshots(driver,
									 * browserName, className, testMethodName, "LightBoxFail" + time, test);
									 * CSVWriter.ExtentReporting(browserName, className, testMethodName,
									 * "LightBoxFail" + time, test, TestScript, TestScript,
									 * "Validate if LightBox is displayed", "LightBox should be  displayed",
									 * "LightBox is not displayed", "Fail", "Yes");
									 * 
									 * }
									 * 
									 * WebElement closeButtonElement = driver
									 * .findElement(By.xpath("//p[@id = 'lightbox-close-button']"));
									 * 
									 * Thread.sleep(2000); a.moveToElement(closeButtonElement).build().perform();
									 * js.executeScript("arguments[0].click();", closeButtonElement); //
									 * closeButtonElement.click(); getScreenshots(driver, browserName, className,
									 * testMethodName, "LightBoxClose" + time, test);
									 * CSVWriter.ExtentReporting(browserName, className, testMethodName,
									 * "LightBoxClose" + time, test, TestScript, TestScript,
									 * "Validate if LightBox is closed", "LightBox should be  closed",
									 * "LightBox is closed", "Pass", "Yes");
									 */

								} else {

									System.out.println("Metric Value is not as expected");
									getScreenshots(driver, browserName, className, testMethodName,
											"MetricValueFail" + time, test);
									CSVWriter.ExtentReporting(browserName, className, testMethodName,
											"MetricValueFail" + time, test, TestScript, TestScript,
											"Validate if Metric value is " + ExpectedVal,
											"Metric value should be  " + ExpectedVal,
											"Expected Metric Value: " + ExpectedVal + " Displayed value: " + ElementVal,
											"Fail", "Yes");

								}
							}

						}
					} else {

						System.out
								.println("The table graph for the panel  " + panelNameRetrieved + " is not displayed.");
						getScreenshots(driver, browserName, className, testMethodName, "PanelTableFail" + time, test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelTableFail" + time, test,
								TestScript, TestScript, "Validate if panel Table Element is displayed",
								"Table for Panel should be  displayed", "Table for panel is not displayed", "Fail",
								"Yes");

					}

				} else if (panelTableElement == null) {

					wait.until(ExpectedConditions.visibilityOf(panelNameElement));
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", panelNameElement);

					if (panelNameElement.isDisplayed()) {

						String panelNameRetrieved = panelNameElement.getText();
						if (panelNameRetrieved.contains(entryToClickInTableStatus)) {

							System.out.println("The panel name retrived is = " + panelNameRetrieved);
							CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelName" + time, test,
									TestScript, TestScript, "Validate if panel Name is Matching",
									panelNameRetrieved + " should match expected value: " + entryToClickInTableStatus,
									panelNameRetrieved + " is displayed as Expected", "Pass", "No");
						} else {

							System.out.println("The panel name retrived is = " + panelNameRetrieved);
							CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelName" + time, test,
									TestScript, TestScript, "Validate if panel Name is Matching",
									panelNameRetrieved + " should match expected value: " + entryToClickInTableStatus,
									panelNameRetrieved + " is not displayed as Expected: " + entryToClickInTableStatus,
									"Fail", "Yes");

						}
					} else {

						System.out.println("The panel is not displayed.");
						getScreenshots(driver, browserName, className, testMethodName, "PanelNameFail" + time, test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelNameFail" + time, test,
								TestScript, TestScript, "Validate if panel Name Element is displayed",
								" panel Name should be  displayed", "panel Name is not displayed", "Fail", "Yes");

					}

				} else {

					wait.until(ExpectedConditions.visibilityOf(panelNameElement));
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", panelNameElement);

					if (panelNameElement.isDisplayed()) {

						String panelNameRetrieved = panelNameElement.getText();

						System.out.println("The panel name retrived is = " + panelNameRetrieved);
						CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelName" + time, test,
								TestScript, TestScript, "Validate if panel Name Element is displayed",
								panelNameRetrieved + " should be  displayed", panelNameRetrieved + " is displayed",
								"Pass", "No");

						if (panelTableElement.isDisplayed()) {

							String msg = panelTableElement.getText();
							// System.out.println(msg);
							if (msg.contains("No results") || (msg.contains("Regex"))) {

								System.out.println(
										"The table graph for the panel  " + panelNameRetrieved + " is not displayed.");
								getScreenshots(driver, browserName, className, testMethodName, "PanelTableFail" + time,
										test);
								CSVWriter.ExtentReporting(browserName, className, testMethodName,
										"PanelTableFail" + time, test, TestScript, TestScript,
										"Validate if panel Table Element is displayed",
										"Table for Panel should be  displayed", "Table for panel is not displayed",
										"Fail", "Yes");

							} else {
								System.out.println("The table for the panel  " + panelNameRetrieved + " is displayed.");
								getScreenshots(driver, browserName, className, testMethodName, "PanelTable" + time,
										test);
								CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelTable" + time,
										test, TestScript, TestScript, "Validate if panel Table Element is displayed",
										"Table for Panel should be  displayed",
										"Table for " + panelNameRetrieved + " panel is displayed", "Pass", "Yes");

								Thread.sleep(2000);

								if (entryToClickInTableStatus.equalsIgnoreCase("No")) {

									System.out.println("the click inside the table to be ignored.");

								} else {

									/*
									 * List<WebElement> tableRowElements =
									 * driver.findElements(By.xpath(entryToClickInTableStatus + "//tbody//tr"));
									 * 
									 * int totalRowCount = tableRowElements.size();
									 * 
									 * System.out.println("The total row count retrieved is " +
									 * Integer.toString(totalRowCount)); CSVWriter.ExtentReporting(browserName,
									 * className, testMethodName, "PanelTableRow"+time, test, TestScript,
									 * TestScript, "Validate if table rows are displayed",
									 * "Table rows for Panel should be  displayed", totalRowCount+
									 * " rows for is/are displayed", "Pass","No");
									 * 
									 * if (totalRowCount > 0) {
									 * 
									 * Random r = new Random(); int low = 1; int high = totalRowCount;
									 * 
									 * int randomValueToClick = r.nextInt(high - low) + low; String
									 * randomStringValueToClick = Integer.toString(randomValueToClick);
									 * 
									 * System.out.println("The random value selected to click is --> " +
									 * randomStringValueToClick);
									 * 
									 */
									WebElement elementToClickInRow = driver.findElement(By
											.xpath(entryToClickInTableStatus + "//tbody//tr[" + rowelement + "]/td/a"));

									elementToClickInRow.click();
									Thread.sleep(10000);
									js.executeScript("arguments[0].scrollIntoView({block:'center'});",
											elementToClickInRow);
									System.out.println("The value in the row is clicked");

									System.out.println("The cell text is ++++ " + elementToClickInRow.getText());

									String elementToClickInRowText = elementToClickInRow.getText();
									getScreenshots(driver, browserName, className, testMethodName,
											"PanelElementHost" + time, test);
									CSVWriter.ExtentReporting(browserName, className, testMethodName,
											"PanelElementHost" + time, test, TestScript, TestScript,
											"Validate if host name is clickable", "Host should be  clickable",
											"Host is clicked", "Pass", "No");

									//

									WebElement secondElementToClickInRow=null;
									try {
										secondElementToClickInRow= driver.findElement(By.xpath(entryToClickInTableStatus + "//tbody//tr["+ rowelement + "]/td[" + lightboxelement + "]/a"));
									}catch(Exception tb) {
										secondElementToClickInRow= driver.findElement(By.xpath(entryToClickInTableStatus + "//tbody//tr["+ rowelement + "]/td[" + lightboxelement + "]"));
									}
									
									
									wait.until(ExpectedConditions.visibilityOf(secondElementToClickInRow));
									String ElementVal = secondElementToClickInRow.getText();

									// Ranjith if (ElementVal.equalsIgnoreCase(ExpectedVal)) {
									if (ElementVal.equalsIgnoreCase(ExpectedVal) || ElementVal.contains(ExpectedVal)) {
										CSVWriter.ExtentReporting(browserName, className, testMethodName,
												"MetricValue" + time, test, TestScript, TestScript,
												"Validate if Metric value is " + ExpectedVal,
												"Metric value should be  " + ExpectedVal, "Expected Metric Value: "
														+ ExpectedVal + " Displayed value: " + ElementVal,
												"Pass", "No");

										WebElement MetricStatus = driver.findElement(By.xpath(entryToClickInTableStatus
												+ "//tbody//tr[" + rowelement + "]/td[" + lightboxelement + "]/i"));
										String MetricStatusVal = MetricStatus.getAttribute("class");
										if (MetricStatusVal.contains(Status)) {
											getScreenshots(driver, browserName, className, testMethodName,
													"MetricStatus" + time, test);
											CSVWriter.ExtentReporting(browserName, className, testMethodName,
													"MetricStatus" + time, test, TestScript, TestScript,
													"Validate if Metric Status is " + Status,
													"Metric Status should be  " + Status, "Expected Metric Status: "
															+ Status + " Displayed Status: " + MetricStatusVal,
													"Pass", "Yes");

										} else {
											getScreenshots(driver, browserName, className, testMethodName,
													"MetricStatusFail" + time, test);
											CSVWriter.ExtentReporting(browserName, className, testMethodName,
													"MetricStatusFail" + time, test, TestScript, TestScript,
													"Validate if Metric Status is " + Status,
													"Metric Status should be  " + Status, "Expected Metric Status: "
															+ Status + " Displayed Status: " + MetricStatusVal,
													"Fail", "Yes");

										}

										try {
										secondElementToClickInRow.click();

										System.out.println("The value in the row is clicked");

										Thread.sleep(5000);

										WebElement elementInNewPopUp = driver.findElement(
												By.xpath("//h3[contains(text(),'" + elementToClickInRowText + "')]"));
										// *[@class='highcharts-series-group']

										if (elementInNewPopUp.isDisplayed()) {

											System.out.println("The panel is displayed.");

											getScreenshots(driver, browserName, className, testMethodName,
													"LightBox" + time, test);
											CSVWriter.ExtentReporting(browserName, className, testMethodName,
													"LightBox" + time, test, TestScript, TestScript,
													"Validate if LightBox is displayed",
													"LightBox should be  displayed", "LightBox is displayed", "Pass",
													"Yes");

										} else {

											System.out.println("The panel is not displayed.");
											getScreenshots(driver, browserName, className, testMethodName,
													"LightBoxFail" + time, test);
											CSVWriter.ExtentReporting(browserName, className, testMethodName,
													"LightBoxFail" + time, test, TestScript, TestScript,
													"Validate if LightBox is displayed",
													"LightBox should be  displayed", "LightBox is not displayed",
													"Fail", "Yes");

										}

										WebElement closeButtonElement = driver
												.findElement(By.xpath("//p[@id = 'lightbox-close-button']"));

										Thread.sleep(2000);
										a.moveToElement(closeButtonElement).build().perform();
										js.executeScript("arguments[0].click();", closeButtonElement);
										// closeButtonElement.click();
										getScreenshots(driver, browserName, className, testMethodName,
												"LightBoxClose" + time, test);
										CSVWriter.ExtentReporting(browserName, className, testMethodName,
												"LightBoxClose" + time, test, TestScript, TestScript,
												"Validate if LightBox is closed", "LightBox should be  closed",
												"LightBox is closed", "Pass", "Yes");

									}catch(Exception lightbox) {
										System.out.println("Light box or popup are not visible to validate..");
										
									}
									} else {

										System.out.println("Metric Value is not as expected");
										getScreenshots(driver, browserName, className, testMethodName,
												"MetricValueFail" + time, test);
										CSVWriter.ExtentReporting(browserName, className, testMethodName,
												"MetricValueFail" + time, test, TestScript, TestScript,
												"Validate if Metric value is " + ExpectedVal,
												"Metric value should be  " + ExpectedVal, "Expected Metric Value: "
														+ ExpectedVal + " Displayed value: " + ElementVal,
												"Fail", "Yes");

									}
								}

							}
						} else {

							System.out.println(
									"The table graph for the panel  " + panelNameRetrieved + " is not displayed.");
							getScreenshots(driver, browserName, className, testMethodName, "PanelTableFail" + time,
									test);
							CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelTableFail" + time,
									test, TestScript, TestScript, "Validate if panel Table Element is displayed",
									"Table for Panel should be  displayed", "Table for panel is not displayed", "Fail",
									"Yes");

						}

					} else {

						System.out.println("The panel is not displayed.");
						getScreenshots(driver, browserName, className, testMethodName, "PanelNameFail" + time, test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelNameFail" + time, test,
								TestScript, TestScript, "Validate if panel Name Element is displayed",
								" panel Name should be  displayed", "panel Name is not displayed", "Fail", "Yes");

					}

				}

				Thread.sleep(2000);

			} catch (Exception e) {
				// TODO: handle exception

				e.printStackTrace();
				getScreenshots(driver, browserName, className, testMethodName, "PanelValidationFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelValidationFail" + time, test,
						TestScript, TestScript, "Validate if panel displayed", " panel id displayed",
						"panel details are not as  expected", "Fail", "Yes");

			}
		} catch (Exception e) {

		}
	}

	public void KeyValueToValidate(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String path, int ValueCol, String ExpectedVal, String Status, String Key, int KeyCol) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Boolean KeyStatus = false;
		JavascriptExecutor js = (JavascriptExecutor) driver;

		Actions a = new Actions(driver);
		try {

			Thread.sleep(2000);
//			js.executeScript("arguments[0].scrollIntoView({block:'center'});", panelNameElement);
			List<WebElement> keyrows = driver.findElements(By.xpath(path + "//tbody/tr")); // div[@id='summary_table_1']//table/

			int size = keyrows.size();
			System.out.println(size);
			for (int i = 1; i <= size; i++) {
				WebElement keyElement = driver.findElement(By.xpath(path + "//tbody/tr[" + i + "]/td[" + KeyCol + "]"));
				String KeyVal = keyElement.getText();
				System.out.println(KeyVal);
				if (KeyVal.equalsIgnoreCase(Key)) {
					KeyStatus = true;
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", keyElement);
					String MetricValue;
					try{
						MetricValue= driver.findElement(By.xpath(path + "//tbody/tr[" + i + "]/td[" + ValueCol + "]/a")).getText();
					}catch(Exception met) {
						MetricValue= driver.findElement(By.xpath(path + "//tbody/tr[" + i + "]/td[" + ValueCol + "]")).getText();
					}
					System.out.println(MetricValue);
					if (MetricValue.equalsIgnoreCase(ExpectedVal) || MetricValue.contains(ExpectedVal)) {
						CSVWriter.ExtentReporting(browserName, className, testMethodName, "MetricValue" + time, test,
								TestScript, TestScript, "Validate if " + Key + " has metric value  " + ExpectedVal,
								Key + " Metric value should be  " + ExpectedVal, "Expected Metric Value for " + Key
										+ ": " + ExpectedVal + " ; Displayed value: " + MetricValue,
								"Pass", "No");

						//Ranjith if condition to check status
						if (Status != null) {
							WebElement MetricStatus = driver
									.findElement(By.xpath(path + "//tbody/tr[" + i + "]/td[" + ValueCol + "]/i"));
							String MetricStatusVal = MetricStatus.getAttribute("class");
							MetricStatusVal = MetricStatusVal.split("_")[1];
							if (MetricStatusVal.contains(Status)) {
								getScreenshots(driver, browserName, className, testMethodName, "MetricStatus" + time,
										test);
								CSVWriter.ExtentReporting(browserName, className, testMethodName, "MetricStatus" + time,
										test, TestScript, TestScript,
										"Validate if " + Key + " has metric Status  " + Status,
										Key + " Metric Status should be  " + Status, "Expected Metric Status for " + Key
												+ ": " + Status + " ; Displayed Status: " + MetricStatusVal,
										"Pass", "Yes");

							} else {
								getScreenshots(driver, browserName, className, testMethodName,
										"MetricStatusFail" + time, test);
								CSVWriter.ExtentReporting(browserName, className, testMethodName,
										"MetricStatusFail" + time, test, TestScript, TestScript,
										"Validate if " + Key + " has metric Status  " + Status,
										Key + " Metric Status should be  " + Status, "Expected Metric Status for " + Key
												+ ": " + Status + " ; Displayed Status: " + MetricStatusVal,
										"Fail", "Yes");

							}
						}

					}
					break;
				}

			}
			if (!KeyStatus) {
				getScreenshots(driver, browserName, className, testMethodName, "MetricStatusKeyFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "MetricStatusKeyFail" + time, test,
						TestScript, TestScript, "Validate if required key is available",
						"required key should be available", "required key: " + Key + " is not available", "Fail",
						"Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			System.out.println("Metric Value is not as expected");
			getScreenshots(driver, browserName, className, testMethodName, "MetricValueFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "MetricValue" + time, test, TestScript,
					TestScript, "Validate if " + Key + " has metric value  " + ExpectedVal,
					Key + " Metric value should be  " + ExpectedVal,
					"Expected Metric Value for " + Key + ": " + ExpectedVal + " is not diaplyed", "Fail", "Yes");

		}
	}

	public void AlertKeyValueToValidate(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String path, int ValueCol, String ExpectedVal, String Status, int KeyCol, String Key) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Boolean KeyStatus = false;
		JavascriptExecutor js = (JavascriptExecutor) driver;

		Actions a = new Actions(driver);
		try {

			Thread.sleep(2000);
//			js.executeScript("arguments[0].scrollIntoView({block:'center'});", panelNameElement);
			List<WebElement> keyrows = driver.findElements(By.xpath(path + "//tbody/tr")); // div[@id='summary_table_1']//table/

			int size = keyrows.size();
			System.out.println(size);
			for (int i = 1; i <= size; i++) {
				WebElement keyElement = driver.findElement(By.xpath(path + "//tbody/tr[" + i + "]/td[" + KeyCol + "]"));
				String KeyVal = keyElement.getText();
				System.out.println(KeyVal);
				if (KeyVal.equalsIgnoreCase(Key)) {
					KeyStatus = true;
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", keyElement);
					String MetricValue = driver
							.findElement(By.xpath(path + "//tbody/tr[" + i + "]/td[" + ValueCol + "]/a")).getText();
					System.out.println(MetricValue);
					if (MetricValue.equalsIgnoreCase(ExpectedVal)) {
						CSVWriter.ExtentReporting(browserName, className, testMethodName, "MetricValue" + time, test,
								TestScript, TestScript,
								"Validate if Alert/Breach info has " + Key + " and Metric value: " + ExpectedVal,
								"Validate if Alert/Breach info has " + Key + " and Metric value should be  "
										+ ExpectedVal,
								"Displayed Key: " + KeyVal + " ; Displayed value: " + MetricValue, "Pass", "No");

						WebElement MetricStatus = driver
								.findElement(By.xpath(path + "//tbody/tr[" + i + "]/td[" + ValueCol + "]/i"));
						String MetricStatusVal = MetricStatus.getAttribute("class");
						if (MetricStatusVal.contains(Status)) {
							getScreenshots(driver, browserName, className, testMethodName, "MetricStatus" + time, test);
							CSVWriter.ExtentReporting(browserName, className, testMethodName, "MetricStatus" + time,
									test, TestScript, TestScript, "Validate if Metric Status is " + Status,
									"Metric Status should be  " + Status,
									"Expected Metric Status: " + Status + " ; Displayed Status: " + MetricStatusVal,
									"Pass", "Yes");

						} else {
							getScreenshots(driver, browserName, className, testMethodName, "MetricStatusFail" + time,
									test);
							CSVWriter.ExtentReporting(browserName, className, testMethodName, "MetricStatusFail" + time,
									test, TestScript, TestScript, "Validate if Metric Status is " + Status,
									"Metric Status should be  " + Status,
									"Expected Metric Status: " + Status + " ; Displayed Status: " + MetricStatusVal,
									"Fail", "Yes");

						}

					}
					break;
				}

			}
			if (!KeyStatus) {
				// getScreenshots(driver, browserName, className, testMethodName,
				// "MetricStatusFail"+time,test);
				// CSVWriter.ExtentReporting(browserName, className, testMethodName,
				// "MetricStatusFail"+time, test, TestScript, TestScript, "Validate if required
				// key is available", "required key should be available", "required key: "+Key+"
				// is not available", "Fail","Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			System.out.println("Metric Value is not as expected");
			getScreenshots(driver, browserName, className, testMethodName, "MetricValueFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "MetricValueFail" + time, test,
					TestScript, TestScript, "Validate if Metric value is " + ExpectedVal,
					"Metric value should be  " + ExpectedVal,
					"Expected Metric Value: " + ExpectedVal + " is not displayed", "Fail", "Yes");

		}
	}

	public void panelToValidateLightBox(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String entryToClickInTableStatus, int lightboxelement) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		try {

			Thread.sleep(2000);

			List<WebElement> tableRowElements = driver
					.findElements(By.xpath(entryToClickInTableStatus + "//tbody//tr"));

			int totalRowCount = tableRowElements.size();

			System.out.println("The total row count retrieved is " + Integer.toString(totalRowCount));
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelTableRow" + time, test, TestScript,
					TestScript, "Validate if table rows are displayed", "Table rows for Panel should be  displayed",
					totalRowCount + " rows for is/are displayed", "Pass", "No");

			if (totalRowCount > 0) {

				Random r = new Random();
				int low = 1;
				int high = totalRowCount;

				int randomValueToClick = r.nextInt(high - low) + low;
				String randomStringValueToClick = Integer.toString(randomValueToClick);

				System.out.println("The random value selected to click is --> " + randomStringValueToClick);

				WebElement elementToClickInRow = driver.findElement(
						By.xpath(entryToClickInTableStatus + "//tbody//tr[" + randomStringValueToClick + "]/td/a"));

				js.executeScript("arguments[0].scrollIntoView({block:'center'});", elementToClickInRow);

				System.out.println("The cell text is ++++ " + elementToClickInRow.getText());

				String elementToClickInRowText = elementToClickInRow.getText();
				getScreenshots(driver, browserName, className, testMethodName, "PanelElementHost" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelElementHost" + time, test,
						TestScript, TestScript, "Validate if host name is clickable", "Host should be  clickable",
						"Host is clicked", "Pass", "Yes");

				Thread.sleep(10000);

				WebElement secondElementToClickInRow = driver.findElement(By.xpath(entryToClickInTableStatus
						+ "//tbody//tr[" + randomStringValueToClick + "]/td[" + lightboxelement + "]/a"));

				secondElementToClickInRow.click();

				System.out.println("The value in the row is clicked");

				Thread.sleep(20000);

				WebElement elementInNewPopUp = driver.findElement(By.xpath("(//h3[contains(text(),'"
						+ elementToClickInRowText + "')])|(//h2[contains(text(),'" + elementToClickInRowText + "')])"));

				if (elementInNewPopUp.isDisplayed()) {

					System.out.println("The panel is displayed.");

					getScreenshots(driver, browserName, className, testMethodName, "LightBox" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "LightBox" + time, test,
							TestScript, TestScript, "Validate if LightBox is displayed",
							"LightBox should be  displayed", "LightBox is displayed", "Pass", "Yes");

				} else {

					System.out.println("The panel is not displayed.");
					getScreenshots(driver, browserName, className, testMethodName, "LightBoxFail" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "LightBoxFail" + time, test,
							TestScript, TestScript, "Validate if LightBox is displayed",
							"LightBox should be  displayed", "LightBox is not displayed", "Fail", "Yes");

				}
				try {
					WebElement closeButtonElement = driver.findElement(By.xpath("//p[@id = 'lightbox-close-button']"));
					Thread.sleep(2000);
					a.moveToElement(closeButtonElement).build().perform();
					js.executeScript("arguments[0].click();", closeButtonElement);
					// closeButtonElement.click();
					getScreenshots(driver, browserName, className, testMethodName, "LightBoxClose" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "LightBoxClose" + time, test,
							TestScript, TestScript, "Validate if LightBox is closed", "LightBox should be  closed",
							"LightBox is closed", "Pass", "Yes");

				} catch (Exception e) {
					// WebElement closeButtonElement = driver.findElement(By.xpath("//p[@id =
					// 'lightbox-close-button']"));
					secondElementToClickInRow.click();
					Thread.sleep(2000);

					// js.executeScript("arguments[0].click();", closeButtonElement);
					// closeButtonElement.click();
					getScreenshots(driver, browserName, className, testMethodName, "LightBoxClose" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "LightBoxClose" + time, test,
							TestScript, TestScript, "Validate if LightBox is closed", "LightBox should be  closed",
							"LightBox is closed", "Pass", "Yes");

				}
			} else {

				System.out.println("the row count is either zero or no data is found");
				getScreenshots(driver, browserName, className, testMethodName, "NoHosts" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "NoHosts" + time, test, TestScript,
						TestScript, "Validate if Hosts are present", "Hosts should be avaialbe", "No hosts available",
						"Info", "Yes");

			}

			Thread.sleep(2000);

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "PanelValidationFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "PanelValidationFail" + time, test,
					TestScript, TestScript, "Validate if panel displayed", " panel id displayed",
					"panel details are not as  expected", "Fail", "Yes");

		}
	}

	public void clickBreachInformation(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript) {
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

		try {
			// Thread.sleep(10000);

			WebElement breachInformationExpandButtonElement = driver
					.findElement(By.xpath("//div[contains(text(),'Breach Information')]"));

			breachInformationExpandButtonElement.click();

			Thread.sleep(5000);

			WebElement panelNameElement = driver.findElement(By.xpath("//h2[text() = 'Breach Information']"));
			WebElement panelTableElement = driver.findElement(By.xpath("//div[@id = 'alert_table_1']//table"));

			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(breachInformationExpandButtonElement));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", breachInformationExpandButtonElement);

			if (breachInformationExpandButtonElement.isDisplayed()) {

				String panelNameRetrieved = breachInformationExpandButtonElement.getText();

				System.out.println("The panel name retrived is = " + panelNameRetrieved);

				if (panelTableElement.isDisplayed()) {

					System.out.println("The table for the panel  " + panelNameRetrieved + " is displayed.");

					Thread.sleep(2000);
					getScreenshots(driver, browserName, className, testMethodName, "Breaches" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "Breaches" + time, test,
							TestScript, TestScript, "Validate if Breaches panel  is displayed",
							" Breaches panel  should be  displayed", "Breches panel  is  displayed", "Pass", "Yes");

				} else {

					System.out.println("The table for the panel  " + panelNameRetrieved + " is not displayed.");
					getScreenshots(driver, browserName, className, testMethodName, "BreachesNoData" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "BreachesNoData" + time, test,
							TestScript, TestScript, "Validate if Breaches panel  is displayed",
							" Breaches panel  should be  displayed",
							"Breaches panel Name is  displayed and has no data", "Info", "Yes");

				}

			} else {

				System.out.println("The breach information panel name retrived is not displayed ");
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "BreachesNotDisplayed" + time, test,
						TestScript, TestScript, "Validate if Breaches panel  is displayed",
						" Breaches panel  should be  displayed", "Breaches panel  is  not displayed", "Fail", "No");

			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "BreachesFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "BreachesFail" + time, test, TestScript,
					TestScript, "Validate if Breaches panel  is displayed", " Breaches panel  should be  displayed",
					"Breaches panel  is  not displayed", "Fail", "Yes");

		}

	}

	public void clickAlertInformation(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript) {

		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));

		try {
			// Thread.sleep(10000);

			WebElement breachInformationExpandButtonElement = driver
					.findElement(By.xpath("//div[contains(text(),'Alert Information')]"));

			breachInformationExpandButtonElement.click();

			Thread.sleep(5000);

			WebElement panelNameElement = driver.findElement(By.xpath("//h2[text() = 'Alert Information']"));
			WebElement panelTableElement = driver.findElement(By.xpath("//div[@id = 'alert_table_2']//table"));

			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(breachInformationExpandButtonElement));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", breachInformationExpandButtonElement);

			if (breachInformationExpandButtonElement.isDisplayed()) {

				String panelNameRetrieved = breachInformationExpandButtonElement.getText();

				System.out.println("The panel name retrived is = " + panelNameRetrieved);

				if (panelTableElement.isDisplayed()) {

					System.out.println("The table for the panel  " + panelNameRetrieved + " is displayed.");

					Thread.sleep(2000);
					getScreenshots(driver, browserName, className, testMethodName, "Alerts" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "Alerts" + time, test, TestScript,
							TestScript, "Validate if Alerts panel  is displayed", " Alerts panel  should be  displayed",
							"Alerts panel  is  displayed", "Pass", "Yes");

				} else {

					System.out.println("The table for the panel  " + panelNameRetrieved + " is not displayed.");
					getScreenshots(driver, browserName, className, testMethodName, "AlertsNoData" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "AlertsNoData" + time, test,
							TestScript, TestScript, "Validate if Alerts panel  is displayed",
							" Alerts panel  should be  displayed", "Alerts panel Name is  displayed and has no data",
							"Info", "Yes");

				}

			} else {

				System.out.println("The alert information panel name retrived is not displayed ");
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "AlertsPanelNotDisplayed" + time,
						test, TestScript, TestScript, "Validate if Alerts panel  is displayed",
						" Alerts panel  should be  displayed", "Alerts panel  is  not displayed", "Fail", "No");

			}

		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "AlertsFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "AlertsFail" + time, test, TestScript,
					TestScript, "Validate if Alerts panel  is displayed", " Alerts panel  should be  displayed",
					"Alerts panel  is  not displayed", "Fail", "Yes");

		}

	}

	public void toValidatePanelDisplayAndTable(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String moduleName, WebElement tableDataDisplayed) {

		// module name -> panel name
		// moduleWebElement -> panel web element

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		String time = um.timestamp();
		WebElement moduleWebElement = driver.findElement(By.xpath("//h2[text() = '" + moduleName + "']"));

		try {

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", moduleWebElement);

			if (moduleWebElement.isDisplayed()) {

				String moduleValueRetrieved = moduleWebElement.getText();

				System.out.println("The panel " + moduleName + " value retrived is = " + moduleValueRetrieved);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test,
						TestScript, TestScript, "Validate if " + moduleName + " is displayed",
						moduleName + " should be  displayed", moduleName + " is displayed", "Pass", "No");

				if (tableDataDisplayed.isDisplayed()) {

					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"moduleDataDisplayValueCheck" + time, test, TestScript, TestScript,
							"Validate if " + moduleName + " value is appropriate",
							moduleName + " value should be appropriate", moduleName + " value is appropriate", "Pass",
							"No");

				} else {

					getScreenshots(driver, browserName, className, testMethodName,
							"moduleDataDisplayValueCheckFail" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"moduleDataDisplayValueCheckFail" + time, test, TestScript, TestScript,
							"Validate if " + moduleName + " value is appropriate",
							moduleName + " value should be appropriate", moduleName + " value is not appropriate",
							"Fail", "Yes");

				}

			} else {

				System.out.println("The module element is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckFail" + time,
						test, TestScript, TestScript, "Validate if " + moduleName + " is displayed",
						moduleName + " should be  displayed", moduleName + " is not displayed", "Fail", "Yes");

			}

			Thread.sleep(2000);
			getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test,
					TestScript, TestScript, "Validate if moduleNames are displayed", "moduleNames should be  displayed",
					"moduleNames are displayed", "Pass", "Yes");
			/*
			 * String panelNameRetrieved =
			 * driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2")).getText()
			 * ;
			 * 
			 * System.out.println(" the panel name retrieve is " + panelNameRetrieved);
			 */
		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test, TestScript, TestScript, "Validate if moduleNames are displayed",
					"moduleNames should be  displayed", "moduleNames are not displayed", "Fail", "Yes");

		}

	}

	public void toValidatePanelDisplayAndData(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String moduleName, WebElement panelDataDisplayed) {

		// module name -> panel name
		// moduleWebElement -> panel web element

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		JavascriptExecutor js = (JavascriptExecutor) driver;

		String time = um.timestamp();
		WebElement moduleWebElement = driver.findElement(By.xpath("//h2[text() = '" + moduleName + "']"));

		try {

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", moduleWebElement);

			if (moduleWebElement.isDisplayed()) {

				String moduleValueRetrieved = moduleWebElement.getText();

				System.out.println("The panel " + moduleName + " value retrived is = " + moduleValueRetrieved);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test,
						TestScript, TestScript, "Validate if " + moduleName + " is displayed",
						moduleName + " should be  displayed", moduleName + " is displayed", "Pass", "No");

				// div[@id =
				// 'Widget_status_table_1']//*[local-name()='svg']//*[local-name()='g']//*[local-name()='text']

				String panelDataRetrieved = panelDataDisplayed.getText();

				int moduleValueToBeValidated = Integer.valueOf(panelDataRetrieved);

				if (moduleValueToBeValidated >= 0) {

					System.out.println("The module " + moduleName + " value validation is passed and the value is = "
							+ moduleValueToBeValidated);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"moduleDataDisplayValueCheck" + time, test, TestScript, TestScript,
							"Validate if " + moduleName + " value is appropriate",
							moduleName + " value should be appropriate", moduleName + " value is appropriate", "Pass",
							"No");

				} else {

					System.out.println("The module " + moduleName + " value validation is failed and the value is = "
							+ moduleValueToBeValidated);
					getScreenshots(driver, browserName, className, testMethodName,
							"moduleDataDisplayValueCheckFail" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"moduleDataDisplayValueCheckFail" + time, test, TestScript, TestScript,
							"Validate if " + moduleName + " value is appropriate",
							moduleName + " value should be appropriate", moduleName + " value is not appropriate",
							"Fail", "Yes");

				}

			} else {

				System.out.println("The module element is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckFail" + time,
						test, TestScript, TestScript, "Validate if " + moduleName + " is displayed",
						moduleName + " should be  displayed", moduleName + " is not displayed", "Fail", "Yes");

			}

			Thread.sleep(2000);
			getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test,
					TestScript, TestScript, "Validate if moduleNames are displayed", "moduleNames should be  displayed",
					"moduleNames are displayed", "Pass", "Yes");
			/*
			 * String panelNameRetrieved =
			 * driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2")).getText()
			 * ;
			 * 
			 * System.out.println(" the panel name retrieve is " + panelNameRetrieved);
			 */
		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test, TestScript, TestScript, "Validate if moduleNames are displayed",
					"moduleNames should be  displayed", "moduleNames are not displayed", "Fail", "Yes");

		}

	}

	public void clickAnyIconElementAndSelectMonth(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, WebElement OverviewVolumeButton) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Boolean Status = false;
		try {

			List<WebElement> CountOfStatus = driver.findElements(By.xpath("//div[@class='overall_status_count']"));
			int size = CountOfStatus.size();
			for (int a = 0; a < size; a++) {
				int count = Integer.parseInt(CountOfStatus.get(a).getText());
				System.out.println("The value is " + CountOfStatus.get(a).getText() + " at the index " + a);
				if (count > 0) {

					int xpathindex = a + 1;
					System.out
							.println("(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[1]");
					String ClassOfIconTobeclicked = driver
							.findElement(By.xpath(
									"(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[1]"))
							.getAttribute("class").toString();
					System.out.println("Status volume of is" + ClassOfIconTobeclicked + " greater than 0");
					String StatusOfIconTobeclicked = driver
							.findElement(By.xpath(
									"(//div[@class='overall_status_count'])[" + xpathindex + "]//parent::div/div[3]"))
							.getText();
					System.out.println(StatusOfIconTobeclicked + " is to clicked");
					// clickSuccessIconElement( test, browserName, className, testMethodName,
					// TestScript, ClassOfIconTobeclicked ); {
					System.out.println(ClassOfIconTobeclicked);
					OverviewVolumeButton = driver
							.findElement(By.xpath("//div[@class = '" + ClassOfIconTobeclicked + "']"));
					wait.until(ExpectedConditions.elementToBeClickable(OverviewVolumeButton));
					OverviewVolumeButton.click();
					Thread.sleep(10000);
					System.out.println("Click " + StatusOfIconTobeclicked + " icon");
					getScreenshots(driver, browserName, className, testMethodName, "IconClick" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClick" + time, test,
							TestScript, TestScript,
							"Validate if " + StatusOfIconTobeclicked + " icon is displayed and clicked",
							StatusOfIconTobeclicked + " icon should be  clicked",
							StatusOfIconTobeclicked + " icon is clicked", "Pass", "Yes");
					Status = true;
					break;
				}

			}
			if (!Status) {

				WebElement dropDownClick = driver.findElement(By.xpath("(//button[@data-test = 'select'])[3]"));
				WebElement dropDownOptionToClick = driver.findElement(By.xpath("(//button[@data-test = 'option'])[3]"));

				wait.until(ExpectedConditions.elementToBeClickable(dropDownClick));

				dropDownClick.click();

				wait.until(ExpectedConditions.elementToBeClickable(OverviewVolumeButton));

				dropDownOptionToClick.click();

				getScreenshots(driver, browserName, className, testMethodName, "IconClickNoData" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClickNoData" + time, test,
						TestScript, TestScript,
						"Validate if data for any of the overview status is >0  and click on its icon",
						"Atleast one data for any of the overview status should be >0  and its icon should be  clicked",
						"All icons have <0 value for overview status - No data present", "Info", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "IconClickFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "IconClickFail" + time, test, TestScript,
					TestScript, "Validate if data for any of the overview status is >0  and click on its icon",
					"Atleast one data for any of the overview status should be >0  and its icon should be  clicked",
					" No data present to click on overview status icons", "Fail", "Yes");

		}
	}

	public void ValidateUIDCount(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String ElementPath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			WebElement UIDCount = driver.findElement(By.xpath(ElementPath));
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(UIDCount));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", UIDCount);

			if (UIDCount.isDisplayed()) {

				String UIDDataRetrieved = UIDCount.getText();
				System.out.println(UIDDataRetrieved);
				if (ElementPath.contains("p")) {
					UIDDataRetrieved = UIDDataRetrieved.split("Count of alerts: ")[1];
					System.out.println(UIDDataRetrieved);
					// UIDDataRetrieved= UIDDataRetrieved.split(":")[1];
					System.out.println(UIDDataRetrieved + " is the alert count");

				}
				int UIDValue = Integer.parseInt(UIDDataRetrieved);
				System.out.println("The UID count  retrived is = " + UIDValue);
				if (UIDValue > 0) {
					getScreenshots(driver, browserName, className, testMethodName, "UIDValue" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "UIDValue" + time, test,
							TestScript, TestScript, "Validate if data available is >0", "data available should be >0",
							UIDValue + " is the data count present", "Pass", "Yes");

				} else {
					getScreenshots(driver, browserName, className, testMethodName, "UIDValueFail" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "UIDValueFail" + time, test,
							TestScript, TestScript, "Validate if data available is >0", "data available should be >0",
							UIDValue + " is the data count present", "Fail", "Yes");

				}
			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "UIDValue" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "UIDValue" + time, test, TestScript,
					TestScript, "Validate if data available is >0", "data available should be >0",
					" No data is present", "Fail", "Yes");

		}
	}

	public void EnterValueInAlertsInput(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {
			WebElement AlertInputField = driver
					.findElement(By.xpath("//div[@id='alert360_panel_4']//div[@id='search_value_input']//input"));
			Thread.sleep(2000);
			wait.until(ExpectedConditions.visibilityOf(AlertInputField));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", AlertInputField);
			AlertInputField.click();
			AlertInputField.clear();
			a.moveToElement(AlertInputField).click(AlertInputField).sendKeys("*").keyDown(Keys.ENTER).keyUp(Keys.ENTER)
					.build().perform();
			sleep(10000);
			WebElement Table = driver.findElement(By.xpath("//div[@id='alert360_panel_4']//table/tbody"));
			if (Table.isDisplayed()) {
				getScreenshots(driver, browserName, className, testMethodName, "SearchIntegrationNumbers" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "SearchIntegrationNumbers" + time,
						test, TestScript, TestScript, "Validate if SearchIntegrationNumbers table is displayed",
						"SearchIntegrationNumbers table should be displayed",
						"SearchIntegrationNumbers table is displayed", "Pass", "Yes");

			} else {
				getScreenshots(driver, browserName, className, testMethodName, "SearchIntegrationNumbersFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "SearchIntegrationNumbersFail" + time,
						test, TestScript, TestScript, "Validate if SearchIntegrationNumbers table is displayed",
						"SearchIntegrationNumbers table should be displayed",
						"SearchIntegrationNumbers table is not displayed", "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "SearchIntegrationNumbersException" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"SearchIntegrationNumbersException" + time, test, TestScript, TestScript,
					"Validate if SearchIntegrationNumbers table is displayed",
					"SearchIntegrationNumbers table should be displayed",
					"SearchIntegrationNumbers table is not displayed", "Fail", "Yes");

		}
	}

	public void SelectTopologyviews(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String path, int valuetoselect, Boolean Status, String secondpath) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		try {

			WebElement Header = driver.findElement(By.xpath("//div[@class='config-title']/h2"));
			String text = Header.getText();
			if (Status) {

				Assert.assertTrue(text.contains("STACK Technical Topology"));
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "TopologyViewHeader" + time, test,
						TestScript, TestScript, "Validate if Topology header is proper",
						"Topology header should be proper", text + " header is displayed", "Pass", "No");

			} else {
				Assert.assertTrue(text.contains("STACK Business Topology"));
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "TopologyViewHeader" + time, test,
						TestScript, TestScript, "Validate if Topology header is proper",
						"Topology header should be proper", text + " header is displayed", "Pass", "No");

			}

			try {
				WebElement fieldval = driver.findElement(By.xpath("//select[@id = '" + path + "']/parent::div/div"));
				String Field = fieldval.getText();

				WebElement SelectTenantorView = driver.findElement(By.xpath("//select[@id='" + path + "']"));
				Thread.sleep(2000);
				wait.until(ExpectedConditions.visibilityOf(SelectTenantorView));
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", SelectTenantorView);

				if (SelectTenantorView.isDisplayed()) {
					SelectTenantorView.click();
					WebElement DropdownOptions = driver
							.findElement(By.xpath("//select[@id = '" + path + "']/option[" + valuetoselect + "]"));
					DropdownOptions.click();
					String drodpwnval = DropdownOptions.getText();
					sleep(5000);
					getScreenshots(driver, browserName, className, testMethodName, "TenantorView" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "TenantorView" + time, test,
							TestScript, TestScript, "Validate if TenantorView  is selected",
							"TenantorView should be selected", drodpwnval + " is Selected", "Info", "Yes");

					if (Status) {
						WebElement ViewID = driver.findElement(By.xpath("//select[@id='" + path + "']"));
						Thread.sleep(2000);
						wait.until(ExpectedConditions.visibilityOf(ViewID));
						js.executeScript("arguments[0].scrollIntoView({block:'center'});", ViewID);
						ViewID.click();
						WebElement DropdownOptions2 = driver
								.findElement(By.xpath("//select[@id = '" + secondpath + "']/option[2]"));
						DropdownOptions.click();
						String drodpwnval2 = DropdownOptions.getText();
						sleep(5000);
						getScreenshots(driver, browserName, className, testMethodName, "ViewID" + time, test);
						CSVWriter.ExtentReporting(browserName, className, testMethodName, "ViewID" + time, test,
								TestScript, TestScript, "Validate if viewid is selected", "ViewID should be selected",
								drodpwnval2 + " is Selected", "Info", "Yes");

					}

				} else {
					getScreenshots(driver, browserName, className, testMethodName, "TenantorViewFail" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "TenantorViewFail" + time, test,
							TestScript, TestScript, "Validate if TenantorView  is selected",
							"TenantorView should be selected", "TenantorView is not Selected", "Fail", "Yes");

				}

			} catch (Exception e) {
				// TODO: handle exception

				e.printStackTrace();
				getScreenshots(driver, browserName, className, testMethodName, "TenantorViewException" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "TenantorViewException" + time, test,
						TestScript, TestScript, "Validate if TenantorView  is selected",
						"TenantorView should be selected", "TenantorView is not Selected", "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "TopologyViewFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "TopologyViewFail" + time, test,
					TestScript, TestScript, "Validate if Topology header is proper", "Topology header should be proper",
					"Topology header is not proper", "Fail", "Yes");

		}
	}

	public void StackHealthmoduleDataDisplayCheck(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String moduleName) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();

		try {
			WebElement module = driver.findElement(By.xpath("//div[@data-status= '" + moduleName + "']"));

			if (module.isDisplayed()) {

				WebElement moduleWebElement = driver
						.findElement(By.xpath("//div[@data-status= '" + moduleName + "']/div[1]"));

				String moduleValueRetrieved = moduleWebElement.getText();

				System.out.println("The module " + moduleName + " value retrived is = " + moduleValueRetrieved);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheck" + time, test,
						TestScript, TestScript, "Validate if " + moduleName + " is displayed",
						moduleName + " should be  displayed", moduleName + " is displayed", "Pass", "No");

				WebElement moduleWebElementValue = driver
						.findElement(By.xpath("//div[@data-status= '" + moduleName + "']/div[2]"));

				String moduleWebElementValueValueRetrieved = moduleWebElementValue.getText();

				if (moduleWebElementValueValueRetrieved.contains("waiting for data..")) {

					System.out.println("The module " + moduleName + " value is not loaded");
					getScreenshots(driver, browserName, className, testMethodName,
							"moduleDataDisplayValueCheckFail" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"moduleDataDisplayValueCheckFail" + time, test, TestScript, TestScript,
							"Validate if " + moduleName + " value is displayed",
							moduleName + " value should be appropriate", moduleName + " value is not loaded", "Fail",
							"Yes");

				} else {

					getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayValueCheck" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"moduleDataDisplayValueCheck" + time, test, TestScript, TestScript,
							"Validate if " + moduleName + " value is displayed",
							moduleName + " value should be appropriate", moduleName + " value is loaded", "Pass",
							"Yes");

				}

			}
		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test, TestScript, TestScript, "Validate if moduleNames are displayed",
					"moduleNames should be  displayed", "moduleNames are not displayed", "Fail", "Yes");

		}
	}

	public void RunHealthCheck(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();

		try {
			WebElement Start = driver.findElement(By.xpath("//input[@id='button_touch']"));
			wait.until(ExpectedConditions.elementToBeClickable(Start));
			WebElement LoadingBar = driver.findElement(By.xpath("//div[@id='pg_bar']"));
			wait.until(ExpectedConditions.visibilityOf(LoadingBar));
			WebElement LoadingBarProgress = driver.findElement(By.xpath("//div[@id='pg_number']"));
			wait.until(ExpectedConditions.visibilityOf(LoadingBarProgress));
			String Value = LoadingBarProgress.getText();
			System.out.println("Loading Bar Value before Start is : " + Value);
			Start.click();
			sleep(20000);
			String ValueAfterStart = LoadingBarProgress.getText();
			System.out.println("Loading Bar Value before Start is : " + Value);
			if (ValueAfterStart.contains("100%")) {
				getScreenshots(driver, browserName, className, testMethodName, "HealthCheckLoading" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "HealthCheckLoading" + time, test,
						TestScript, TestScript, "Validate if HealthCheck is run and loaded properly",
						"HealthCheck should be Loaded and appropriate",
						" HealthCheck is loaded and the value is: " + ValueAfterStart, "Pass", "Yes");
			} else {
				getScreenshots(driver, browserName, className, testMethodName, "HealthCheckLoadingFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "HealthCheckLoadingFail" + time, test,
						TestScript, TestScript, "Validate if HealthCheck is run and loaded properly",
						"HealthCheck should be Loaded and appropriate",
						" HealthCheck is not loaded and the value is: " + ValueAfterStart, "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "HealthCheckLoadingException" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "HealthCheckLoadingException" + time,
					test, TestScript, TestScript, "Validate if HealthCheck is run and loaded properly",
					"HealthCheck should be Loaded and appropriate", " HealthCheck is not loaded", "Fail", "Yes");

		}
	}

	public void SelectFilterValidation(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String filter, String FilterValue) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {

			// offline - '//div[@id='online_filter_input']//span[@data-test='label']'
			// Blackout - '//div[@id='blackout_filter_input']//span[@data-test='label']'
			// Blacklist - '//div[@id='blacklist_filter_input']//span[@data-test='label']'
			WebElement FilterElement = driver
					.findElement(By.xpath("//div[@id='" + filter + "_filter_input']//span[@data-test='label']"));

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", FilterElement);
			wait.until(ExpectedConditions.elementToBeClickable(FilterElement));
			FilterElement.click();
			sleep(3000);
			WebElement filterdropdown = driver.findElement(By.xpath("//*[@data-test='results-menu']"));

			if (filterdropdown.isDisplayed()) {

				WebElement FilterOption = driver
						.findElement(By.xpath("//*[@data-test='results-menu']//div//*[text()='" + FilterValue + "']"));
				wait.until(ExpectedConditions.visibilityOf(FilterOption));
				FilterOption.click();
				Thread.sleep(1000);
				getScreenshots(driver, browserName, className, testMethodName, filter + "ValueCheck", test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, filter + "ValueCheck", test,
						TestScript, TestScript, "Validate if " + FilterValue + " is Selected under " + filter,
						FilterValue + " should be  selected under " + filter,
						FilterValue + " is Selected under " + filter, "Pass", "Yes");
				WebElement Reload = driver.findElement(By.xpath("//div[text()='Reload']"));
				// Ranjith
				//js.executeScript("arguments[0].scrollIntoView(true);", Reload);
				System.out.println("Reload click");
				a.moveToElement(Reload).click(Reload).build().perform();
				System.out.println("Reload clicked");
				Thread.sleep(10000);

			} else {

				System.out.println(filter + " is not selected properly and dropdown is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName, "FilterDropdownDisplayCheckFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"FilterDropdownDisplayCheckFail" + time, test, TestScript, TestScript,
						"Validate if " + filter + " is selected and dropdown displayed",
						filter + " dropdown should be  displayed", filter + " dropdown is not displayed", "Fail",
						"Yes");

			}

			/*
			 * Thread.sleep(2000); getScreenshots(driver, browserName, className,
			 * testMethodName, "moduleDataDisplayCheck"+time,test);
			 * CSVWriter.ExtentReporting(browserName, className,
			 * testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
			 * "Validate if moduleNames are displayed",
			 * moduleName+" - moduleName should be  displayed",
			 * moduleName+" - module is displayed with Expected value:"+modulevalue,
			 * "Pass","Yes");
			 */

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "FilterValidationFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "FilterValidationFail" + time, test,
					TestScript, TestScript, "Validate if " + filter + " is selected and dropdown displayed",
					filter + " dropdown should be  displayed", filter + " dropdown is not displayed", "Fail", "Yes");

		}
	}

	public void FilterValueValidation(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String Filter, String Key, String Path) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			// driver.navigate().refresh();
			// WebElement Reload = driver.findElement(By.xpath("//div[text()='Reload']"));
			// js.executeScript("arguments[0].scrollIntoView({block:'center'});", Reload);
			// Reload.click();
			Thread.sleep(5000);

			WebElement SummaryTableFirstElement = driver.findElement(By.xpath(Path));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", SummaryTableFirstElement);
			wait.until(ExpectedConditions.visibilityOf(SummaryTableFirstElement));
			Thread.sleep(3000);
			String KeyValue = SummaryTableFirstElement.getText();
			if (KeyValue.contains(Key)) {

				System.out.println(Filter + " Value is " + KeyValue);
				getScreenshots(driver, browserName, className, testMethodName, "FilterValueValidation" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "FilterValueValidation" + time, test,
						TestScript, TestScript, "Validate if " + Filter + " value is " + Key,
						Filter + " value should be " + Key,
						Filter + " value is " + KeyValue + " Expected Value: " + Key, "Pass", "Yes");

			} else {

				getScreenshots(driver, browserName, className, testMethodName, "FilterValueValidationFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "FilterValueValidationFail" + time,
						test, TestScript, TestScript, "Validate if " + Filter + " value is " + Key,
						Filter + " value should be " + Key,
						Filter + " value is " + KeyValue + " Expected Value: " + Key, "Fail", "Yes");

			}
			/*
			 * Thread.sleep(2000); getScreenshots(driver, browserName, className,
			 * testMethodName, "moduleDataDisplayCheck"+time,test);
			 * CSVWriter.ExtentReporting(browserName, className,
			 * testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
			 * "Validate if moduleNames are displayed",
			 * moduleName+" - moduleName should be  displayed",
			 * moduleName+" - module is displayed with Expected value:"+modulevalue,
			 * "Pass","Yes");
			 */

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "FilterValueValidationFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "FilterValueValidationFail" + time, test,
					TestScript, TestScript, "Validate if " + Filter + " value is " + Key,
					Filter + " value should be " + Key, Filter + " value is not " + Key, "Fail", "Yes");

		}
	}

	public void HeaderInfoValidation(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String Hosts, String Online, String Offline) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Actions a = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			 sleep(3000);

			WebElement HeaderInfo = driver.findElement(By.xpath("//p[@id='host_information_text_1']"));
			// js.executeScript("arguments[0].scrollIntoView({block:'center'});",
			// SummaryTableFirstElement);
			wait.until(ExpectedConditions.visibilityOf(HeaderInfo));
			sleep(3000);
			String HeaderValue = HeaderInfo.getText();
			String Value = HeaderValue.split("-")[1];
			a.doubleClick(HeaderInfo).build().perform();
			System.out.println(Value);
			if ((HeaderValue.contains(Hosts + " Host(s) Monitored (Online: " + Online + " | Offline: " + Offline + ")"))
					|| HeaderValue
							.contains(Hosts + " Key(s) Monitored (Healthy: " + Online + " | Unhealthy: " + Offline)
					|| HeaderValue.contains(Hosts + " Key(s) Monitored (Exist: " + Online + " | Missing: " + Offline)
					|| HeaderValue
							.contains(Hosts + " Host(s) Monitored (Reachable: " + Online + " | Unreachable: " + Offline)
					|| HeaderValue
							.contains(Hosts + " Device(s) Monitored (Online: " + Online + " | Offline: " + Offline)
					|| HeaderValue
							.contains(Hosts + " Key(s) Monitored (Available: " + Online + " | Unavailable: " + Offline)
					|| HeaderValue
							.contains(Hosts + " API(s) Monitored (Available: " + Online + " | Unavailable: " + Offline)
					|| HeaderValue
							.contains(Hosts + " Service(s) Monitored (Installed: " + Online + " | Missing: " + Offline)
					|| HeaderValue
							.contains(Hosts + " URL(s) Monitored (Available: " + Online + " | Unavailable: " + Offline)
					|| HeaderValue
							.contains(Hosts + " Process(es) Monitored (Online: " + Online + " | Offline: " + Offline)
					|| HeaderValue.contains(Hosts + " Node(s) Monitored (Online: " + Online + " | Offline: " + Offline)
					|| HeaderValue
							.contains(Hosts + " Key(s) Monitored (Online: " + Online + " | Offline: " + Offline + ")")
					|| HeaderValue.contains(
							Hosts + " Cluster(s) Monitored (Online: " + Online + " | Offline: " + Offline + ")")
					|| HeaderValue.contains(
							Hosts + " Cluster(s) Monitored (Available: " + Online + " | Unavailable: " + Offline + ")")) {

				System.out.println(HeaderValue+" is matching expected value");
				getScreenshots(driver, browserName, className, testMethodName, "HeaderInfoValidation" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "HeaderInfoValidation" + time, test,
						TestScript, TestScript,
						"Validate if there are " + Hosts + " Hosts, " + Online + " :Online, " + Offline
								+ " :Offline Keys",
						"There  should be " + Hosts + " Hosts, " + Online + " :Online, " + Offline + " :Offline Keys",
						Value + " is displayed and is as expected count", "Pass", "Yes");

			} else {

				getScreenshots(driver, browserName, className, testMethodName, "HeaderInfoValidationFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "HeaderInfoValidationFail" + time,
						test, TestScript, TestScript,
						"Validate if there are " + Hosts + " Hosts, " + Online + " :Online, " + Offline
								+ " :Offline Keys",
						"There  should be " + Hosts + " Hosts, " + Online + " :Online, " + Offline + " :Offline Keys",
						Value + " is displayed and is not as expected count", "Fail", "Yes");

			}
			/*
			 * Thread.sleep(2000); getScreenshots(driver, browserName, className,
			 * testMethodName, "moduleDataDisplayCheck"+time,test);
			 * CSVWriter.ExtentReporting(browserName, className,
			 * testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
			 * "Validate if moduleNames are displayed",
			 * moduleName+" - moduleName should be  displayed",
			 * moduleName+" - module is displayed with Expected value:"+modulevalue,
			 * "Pass","Yes");
			 */

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "HeaderInfoValidationFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "HeaderInfoValidationFail" + time, test,
					TestScript, TestScript,
					"Validate if there are " + Hosts + " Hosts, " + Online + " :Online, " + Offline + " :Offline Keys",
					"There  should be " + Hosts + " Hosts, " + Online + " :Online, " + Offline + " :Offline Keys",
					" Count of keys displayed is not as expected count", "Fail", "Yes");

		}
	}

	public void HeaderInfoValidationHyperV(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String ClusterHosts, String ClusterOnline, String ClusterOffline, String NonClusterHosts,
			String NonClusterOnline, String NonClusterOffline) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		Actions a = new Actions(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			// sleep(3000);

			WebElement HeaderInfo = driver.findElement(By.xpath("//p[@id='host_information_text_1']"));
			// js.executeScript("arguments[0].scrollIntoView({block:'center'});",
			// SummaryTableFirstElement);
			wait.until(ExpectedConditions.visibilityOf(HeaderInfo));
			sleep(3000);
			String HeaderValue = HeaderInfo.getText();
			String Value = HeaderValue.split("-")[1];
			a.doubleClick(HeaderInfo).build().perform();
			System.out.println(Value);
			if (HeaderValue.contains(ClusterHosts + " Cluster(s) Monitored (Online: " + ClusterOnline + " | Offline: "
					+ ClusterOffline + ") | " + NonClusterHosts + " Non-Cluster Node(s) Monitored (Online: "
					+ NonClusterOnline + " | Offline: " + NonClusterOffline + ")")) {
				getScreenshots(driver, browserName, className, testMethodName, "HeaderInfoValidation" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "HeaderInfoValidation" + time, test,
						TestScript, TestScript, "Validate if Hosts count is as expected",
						"There  should be " + ClusterHosts + " Cluster Hosts, " + NonClusterHosts
								+ " :Non cluste hosts",
						Value + " is displayed and is as expected count", "Pass", "Yes");

			} else {

				getScreenshots(driver, browserName, className, testMethodName, "HeaderInfoValidationFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "HeaderInfoValidationFail" + time,
						test, TestScript, TestScript, "Validate if Hosts count is as expected",
						"There  should be " + ClusterHosts + " Cluster Hosts, " + NonClusterHosts
								+ " :Non cluste hosts",
						Value + " is displayed and is not as expected count", "Fail", "Yes");

			}
			/*
			 * Thread.sleep(2000); getScreenshots(driver, browserName, className,
			 * testMethodName, "moduleDataDisplayCheck"+time,test);
			 * CSVWriter.ExtentReporting(browserName, className,
			 * testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
			 * "Validate if moduleNames are displayed",
			 * moduleName+" - moduleName should be  displayed",
			 * moduleName+" - module is displayed with Expected value:"+modulevalue,
			 * "Pass","Yes");
			 */

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "HeaderInfoValidationFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "HeaderInfoValidationFail" + time, test,
					TestScript, TestScript, "Validate if Hosts count is as expected",
					"There  should be " + ClusterHosts + " Cluster Hosts, " + NonClusterHosts + " :Non cluste hosts",
					"Value  displayed  is not as expected count", "Fail", "Yes");

		}
	}

	public void ValidateSummaryPanelKeyCount(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String xpath, int Hosts) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			// sleep(10000);
			sleep(3000);
			List<WebElement> SummaryTableElements = driver.findElements(By.xpath(xpath + "//table/tbody/tr"));// div[@id='summary_table_1']
			// js.executeScript("arguments[0].scrollIntoView({block:'center'});",
			// SummaryTableElements.get(1));
			int keycount = SummaryTableElements.size();
			System.out.println(keycount);
			if (Hosts > 10) {
				List<WebElement> PageNavigatorCount = driver
						.findElements(By.xpath(xpath + "//div[@class='splunk-view splunk-paginator']//a"));
				int c1 = PageNavigatorCount.size();
				c1 = c1 - 2;
				System.out.println(c1);
				int sum = c1;
				System.out.println(sum);
				for (int i = 1; i < sum; i++) {
					// int count = keycount;
					System.out.println(keycount);
					WebElement PageNavigator = driver.findElement(By
							.xpath(xpath + "//div[@class='splunk-view splunk-paginator']//a[contains(text(),'Next')]"));
					wait.until(ExpectedConditions.elementToBeClickable(PageNavigator));
					PageNavigator.click();
					sleep(5000);
					List<WebElement> SummaryTableElements1 = driver.findElements(By.xpath(xpath + "//table/tbody/tr"));
					int nextpagecount = SummaryTableElements1.size();
					System.out.println(nextpagecount);
					keycount = keycount + nextpagecount;
					System.out.println(keycount);

				}
			}

			if (keycount == Hosts) {
				getScreenshots(driver, browserName, className, testMethodName, "ValidateSummaryPanelKeyCount" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateSummaryPanelKeyCount" + time,
						test, TestScript, TestScript, "Validate if there are " + Hosts,
						"There  should be " + Hosts + " Hosts",
						"Expected Host Count: " + Hosts + " Available Hosts: " + keycount, "Pass", "Yes");

			} else {

				getScreenshots(driver, browserName, className, testMethodName,
						"ValidateSummaryPanelKeyCountFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"ValidateSummaryPanelKeyCountFail" + time, test, TestScript, TestScript,
						"Validate if there are " + Hosts, "There  should be " + Hosts + " Hosts",
						"Expected Host Count: " + Hosts + " Available Hosts: " + keycount, "Fail", "Yes");

			}
			/*
			 * Thread.sleep(2000); getScreenshots(driver, browserName, className,
			 * testMethodName, "moduleDataDisplayCheck"+time,test);
			 * CSVWriter.ExtentReporting(browserName, className,
			 * testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
			 * "Validate if moduleNames are displayed",
			 * moduleName+" - moduleName should be  displayed",
			 * moduleName+" - module is displayed with Expected value:"+modulevalue,
			 * "Pass","Yes");
			 */

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "ValidateSummaryPanelKeyCount" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateSummaryPanelKeyCount" + time,
					test, TestScript, TestScript, "Validate if there are " + Hosts,
					"There  should be " + Hosts + " Hosts",
					"The Dashboard doesn't have expected number of host: " + Hosts, "Fail", "Yes");

		}
	}

	public void ValidateFirstPageNavigation(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			// sleep(10000);

			WebElement FirstPage = driver.findElement(
					By.xpath("//div[@id='summary_table_1']//div[@class='splunk-view splunk-paginator']//a[2]"));
			wait.until(ExpectedConditions.elementToBeClickable(FirstPage));
			FirstPage.click();
			sleep(5000);
			List<WebElement> SummaryTableElements = driver
					.findElements(By.xpath("//div[@id='summary_table_1']//table/tbody/tr"));
			int size = SummaryTableElements.size();
			System.out.println(size);
			WebElement SelectedPage = driver.findElement(By.xpath(
					"//div[@id='summary_table_1']//div[@class='splunk-view splunk-paginator']//a[@class='selected']"));

			String text = SelectedPage.getText();
			System.out.println(text);
			if (text.equalsIgnoreCase("1")) {
				getScreenshots(driver, browserName, className, testMethodName, "ValidateFirstPageNavigation" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateFirstPageNavigation" + time,
						test, TestScript, TestScript, "Validate if first page is selected",
						"First page should be selected", "First Page is selected, page no: " + text, "Pass", "Yes");

			} else {

				getScreenshots(driver, browserName, className, testMethodName, "ValidateFirstPageNavigationFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"ValidateFirstPageNavigationFail" + time, test, TestScript, TestScript,
						"Validate if first page is selected", "First page should be selected",
						"First Page is not selected, page no: " + text, "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName,
					"ValidateFirstPageNavigationFailException" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"ValidateFirstPageNavigationFailException" + time, test, TestScript, TestScript,
					"Validate if first page is selected", "First page should be selected", "First Page is not selected",
					"Fail", "Yes");

		}
	}

	public void SelectKeyValidation(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String keypath, String filter, String FilterValue) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {
			sleep(3000);
			// div[@id='key_filter_input']
			// div[@id='affiliated_host_filter_input']//input[@data-test='textbox']
			// selected key - "//div[@id='key_filter_input']//input[@data-test='textbox']"
			// input - "//div[@id='key_filter_input']//input[@data-test='textbox']"

			// RANJITH added try catch to select multi
			WebElement FilterInputBox;
			try {
				FilterInputBox = driver.findElement(By.xpath(keypath + "//input[@data-test='textbox']"));
			} catch (Exception exp) {
				FilterInputBox = driver.findElement(By.xpath(keypath + "//button[@*='select']"));
			}

			// Ranjith
			// js.executeScript("arguments[0].scrollIntoView({block:'center'});",
			// FilterInputBox);
			a.moveToElement(FilterInputBox).click().build().perform();

			// wait.until(ExpectedConditions.visibilityOf(FilterInputBox));
			// wait.until(ExpectedConditions.elementToBeClickable(FilterInputBox));
			// FilterInputBox.click();
			sleep(3000);
			// FilterInputBox.sendKeys(FilterValue);
			WebElement filterdropdown = driver.findElement(By.xpath("//*[@data-test='menu']"));
			a.moveToElement(filterdropdown).build().perform();
			List<WebElement> filterdropdownOptions = driver.findElements(By.xpath("//*[@data-test='menu']//button"));
			int size = filterdropdownOptions.size();
			System.out.println(size);
			if (filterdropdown.isDisplayed()) {

				// wait.until(ExpectedConditions.visibilityOf(FilterInputBox));
				// js.executeScript("arguments[0].scrollIntoView({block:'center'});",
				// FilterInputBox);
				/*
				 * for(int var=1;var<=size;var++) {
				 * 
				 * String dataoption = filterdropdownOptions.get(var).getText();
				 * System.out.println(dataoption); if(dataoption.equalsIgnoreCase(FilterValue))
				 * { filterdropdownOptions.get(var).click(); break; }
				 * 
				 * }
				 */

				// Ranjith
				WebElement dropdownvalue = driver
						.findElement(By.xpath("//*[@data-test='menu']//button//*[text()='" + FilterValue + "']"));
				// a.click(FilterInputBox).sendKeys(FilterValue).sendKeys(Keys.ENTER).pause(1000).build().perform();
				a.moveToElement(dropdownvalue).click().build().perform();
				// a.sendKeys(Keys.ENTER).build().perform();

				sleep(2000);
				WebElement SelectedKey;

				try {
					SelectedKey = driver.findElement(By.xpath(keypath + "//button[last()]//div[@data-test='label']"));
				} catch (Exception sel) {
					SelectedKey = driver.findElement(By.xpath(keypath + "//button//span[@data-test='label']"));
				}
				String Key = SelectedKey.getText();
				System.out.println(Key);
				if (Key.contains(FilterValue)) {

					getScreenshots(driver, browserName, className, testMethodName, filter + "ValueCheck", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, filter + "ValueCheck", test,
							TestScript, TestScript, "Validate if " + FilterValue + " is Selected under " + filter,
							FilterValue + " should be  selected under " + filter, Key + " is Selected under " + filter,
							"Pass", "Yes");
					sleep(7000);
				} else {
					getScreenshots(driver, browserName, className, testMethodName, filter + "ValueCheckFail", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, filter + "ValueCheckFail", test,
							TestScript, TestScript, "Validate if " + FilterValue + " is Selected under " + filter,
							FilterValue + " should be  selected under " + filter,
							FilterValue + " is not Selected under " + filter, "Fail", "Yes");

				}
				// WebElement Clickoutsidedropdown =
				// driver.findElement(By.xpath(keypath+"//*[@class='splunk-choice-input-message']"));
				// Ranjith cmntd below
				// a.sendKeys(Keys.ESCAPE).pause(1000).build().perform();

				// Clickoutsidedropdown.click();

				// WebElement Reload = driver.findElement(By.xpath("//div[text()='Reload']"));
				// js.executeScript("arguments[0].scrollIntoView({block:'center'});", Reload);
				// Reload.click();
				// driver.navigate().refresh();

			} else {

				System.out.println(filter + " is not selected properly and dropdown is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName, "FilterDropdownDisplayCheckFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"FilterDropdownDisplayCheckFail" + time, test, TestScript, TestScript,
						"Validate if " + filter + " is selected and dropdown displayed",
						filter + " dropdown should be  displayed", filter + " dropdown is not displayed", "Fail",
						"Yes");

			}

			/*
			 * Thread.sleep(2000); getScreenshots(driver, browserName, className,
			 * testMethodName, "moduleDataDisplayCheck"+time,test);
			 * CSVWriter.ExtentReporting(browserName, className,
			 * testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
			 * "Validate if moduleNames are displayed",
			 * moduleName+" - moduleName should be  displayed",
			 * moduleName+" - module is displayed with Expected value:"+modulevalue,
			 * "Pass","Yes");
			 */

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "FilterValidationFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "FilterValidationFail" + time, test,
					TestScript, TestScript, "Validate if " + filter + " is selected and dropdown displayed",
					filter + " dropdown should be  displayed", filter + " dropdown is not displayed", "Fail", "Yes");

		}
	}

	public void SelectShowFilters(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String filter) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {

			WebElement ShowFilters = driver.findElement(By.xpath("//div[@class='toggle_filters_label']"));
			String text = ShowFilters.getText();

			if (filter.equalsIgnoreCase("Show Filters")) {
				if (text.equalsIgnoreCase("Hide Filters")) {
					System.out.println("Show filters is already opened");
					getScreenshots(driver, browserName, className, testMethodName, "SelectShowFilters", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectShowFilters", test,
							TestScript, TestScript, "Validate if show filters is Selected",
							"Show filters should be  selected  ",
							" Show filters is Selected under and filter options are displayed", "Pass", "Yes");

				} else {
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", ShowFilters);
					wait.until(ExpectedConditions.visibilityOf(ShowFilters));
					wait.until(ExpectedConditions.elementToBeClickable(ShowFilters));
					ShowFilters.click();
					sleep(3000);
					String text2 = ShowFilters.getText();
					System.out.println(text2);
					wait.until(ExpectedConditions.textToBePresentInElement(ShowFilters, "Hide Filters"));
					WebElement TechnicalDetails = driver
							.findElement(By.xpath("//span[text()='Filter Technical Details']"));
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", TechnicalDetails);
					wait.until(ExpectedConditions.visibilityOf(TechnicalDetails));
					getScreenshots(driver, browserName, className, testMethodName, "SelectShowFilters", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectShowFilters", test,
							TestScript, TestScript, "Validate if show filters is Selected",
							"Show filters should be  selected  ",
							" Show filters is Selected under and filter options are displayed", "Pass", "Yes");

				}
			} else if (filter.equalsIgnoreCase("Hide Filters")) {
				if (text.equalsIgnoreCase("Show Filters")) {
					System.out.println("Show filters is already Hidden");
					getScreenshots(driver, browserName, className, testMethodName, "SelectShowFiltersHide", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectShowFiltersHide", test,
							TestScript, TestScript, "Validate if show filters is Hidden",
							"Show filters should be  hidden ",
							" Show filters is hidden under and filter options are not displayed", "Pass", "Yes");

				} else {
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", ShowFilters);
					wait.until(ExpectedConditions.visibilityOf(ShowFilters));
					wait.until(ExpectedConditions.elementToBeClickable(ShowFilters));
					try {
						a.moveToElement(ShowFilters).click().build().perform();
					}catch(Exception hide) {
						js.executeScript("arguments[0].click();", ShowFilters);
					}
					sleep(3000);
					WebElement TechnicalDetails = driver
							.findElement(By.xpath("//span[text()='Filter Technical Details']"));
					String text2 = ShowFilters.getText();
					wait.until(ExpectedConditions.textToBePresentInElement(ShowFilters, "Show Filters"));
					getScreenshots(driver, browserName, className, testMethodName, "SelectShowFiltersHide", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectShowFiltersHide", test,
							TestScript, TestScript, "Validate if show filters is Hidden",
							"Show filters should be  hidden ",
							" Show filters is hidden under and filter options are not displayed", "Pass", "Yes");

				}
			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "ShowFilterValidationFail", test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ShowFilterValidationFail", test,
					TestScript, TestScript, "Validate if " + filter + " is Selected", filter + " should be  selected  ",
					filter + " is not Selected", "Fail", "Yes");

		}
	}

	public void ValidateSummarySubPanels(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String subpanel, int subfieldelement) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {
			// sleep(10000);

			List<WebElement> SummaryPanelElements = driver
					.findElements(By.xpath("//div[@data-test='radio-bar']/button"));
			// sleep(3000);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", SummaryPanelElements.get(1));
			int panelcount = SummaryPanelElements.size();
			System.out.println(panelcount);
			if (panelcount > 1) {
				WebElement PanelName;

				// ranjith
				try {
					PanelName = driver
							.findElement(By.xpath("//div[@data-test='radio-bar']/button[@label = '" + subpanel + "']"));

				} catch (Exception e) {
					PanelName = driver.findElement(
							By.xpath("//div[@data-test='radio-bar']/button//*[text()='" + subpanel + "']"));
				}
				wait.until(ExpectedConditions.elementToBeClickable(PanelName));
				a.moveToElement(PanelName).click(PanelName).build().perform();
				sleep(3000);
				WebElement Reload = driver.findElement(By.xpath("//div[text()='Reload']"));
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", Reload);
				Reload.click();
				sleep(10000);
				sleep(3000);
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", SummaryPanelElements.get(1));

				// Reload.click();
				// sleep(5000);
				/*
				 * sleep(2000); driver.navigate().refresh(); sleep(8000);
				 */
				WebElement SummaryTableElements1 = driver
						.findElement(By.xpath("//div[@id='summary_table_" + subfieldelement + "']//table/tbody/tr[1]"));
				wait.until(ExpectedConditions.visibilityOf(SummaryTableElements1));
				getScreenshots(driver, browserName, className, testMethodName,
						"ValidateSummarySubPanelsNoPanels" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"ValidateSummarySubPanelsNoPanels" + time, test, TestScript, TestScript,
						"Validate if there are subpanels available", "subpanels  should be available",
						"Expected subpanel " + subpanel + " is  Available and data is loading", "Pass", "Yes");

			}

			else {

				getScreenshots(driver, browserName, className, testMethodName,
						"ValidateSummarySubPanelsNoPanels" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"ValidateSummarySubPanelsNoPanels" + time, test, TestScript, TestScript,
						"Validate if there are subpanels available", "subpanels  should be available",
						"Expected subpanel " + subpanel + " is not Available", "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName,
					"ValidateSummarySubPanelsNoPanelsFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"ValidateSummarySubPanelsNoPanelsFail" + time, test, TestScript, TestScript,
					"Validate if there are subpanels available", "subpanels  should be available",
					"Expected subpanel " + subpanel + " is not Available and data is not loading", "Fail", "Yes");

		}
	}

	public void ValidateReloadReset(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String ReloadReset) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {
			// sleep(10000);

			WebElement ReloadorReset = driver.findElement(By.xpath("//div[text()='" + ReloadReset + "']"));// Reload
			// Ranjith
			// js.executeScript("arguments[0].scrollIntoView({block:'center'});",
			// ReloadorReset);
			a.moveToElement(ReloadorReset).click().build().perform();
			// ReloadorReset.click();
			sleep(10000);

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();

		}
	}

	public void ValidateCopyRight(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String text) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		text="2001-2025 Accenture. All Rights Reserved. Powered By Accenture.";

		try {
			// sleep(10000);

			WebElement copyright = driver.findElement(By.xpath("//div[@id='acn_footer_panel_1']"));
			// sleep(3000);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", copyright);
			a.doubleClick(copyright).build().perform();
			wait.until(ExpectedConditions.visibilityOf(copyright));
			String footertext = driver.findElement(By.xpath("//div[@id='acn_footer_panel_1']//p")).getText();
			System.out.println("Text: " + footertext);
			System.out.println("EText: " + text);
			if (footertext.contains(text)) {
				// Ranjith
				// WebElement copyrightimage =
				// driver.findElement(By.xpath("//div[@id='footerimage']"));

				WebElement copyrightimage = driver
						.findElement(By.xpath("//h2[text()='GenWizard']//..//div[@class='acn-mw-footer-main-logo']"));
				wait.until(ExpectedConditions.visibilityOf(copyrightimage));

				getScreenshots(driver, browserName, className, testMethodName, "ValidateCopyright" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateCopyright" + time, test,
						TestScript, TestScript, "Validate if copyright is displayed as expected",
						"Copyright should be displayed as expected", "Copyright is as expected", "Pass", "Yes");

			}

			else {

				getScreenshots(driver, browserName, className, testMethodName, "ValidateCopyrightFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateCopyrightFail" + time, test,
						TestScript, TestScript, "Validate if copyright is displayed as expected",
						"Copyright should be displayed as expected", "Copyright is not as expected", "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "ValidateCopyrightException" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateCopyrightException" + time, test,
					TestScript, TestScript, "Validate if copyright is displayed as expected",
					"Copyright should be displayed as expected", "Copyright is not as expected", "Fail", "Yes");

		}
	}

	public void ValidateStartResetExport(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String topButton) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {

			WebElement clicktopbtn = driver.findElement(By.xpath("//input[@value='" + topButton + "']"));

			wait.until(ExpectedConditions.elementToBeClickable(clicktopbtn));

			// System.out.println(topButton+"button is visible");
			if (clicktopbtn.isDisplayed()) {
				System.out.println(topButton + "button is visible");
				wait.until(ExpectedConditions.elementToBeClickable(clicktopbtn));
				System.out.println(topButton + "button is Clickable");

				getScreenshots(driver, browserName, className, testMethodName, "Validate" + topButton + "Button" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"Validate" + topButton + "Button" + time, test, TestScript, TestScript,
						"Validate if " + topButton + " is displayed/Clickable as expected",
						topButton + " should be displayed/clickable as expected",
						topButton + " is displayed/clickable as expected", "Pass", "Yes");

				// WebElement zeropercent = driver.findElement(By.xpath("//div[@id='pg_number'
				// and text()='0%']"));
				if (topButton.equalsIgnoreCase("start")) {
					Thread.sleep(5000);

					try {

						String zeropercent = driver.findElement(By.xpath("//div[@id='pg_number']")).getText();

						if (zeropercent.contains("0%")) {
							WebElement clickStart = driver.findElement(By.xpath("//input[@value='Start']"));
							a.moveToElement(clickStart).click().build().perform();
							System.out.println("Clicked " + topButton + " button and data is loading...");
							wait.until(ExpectedConditions
									.invisibilityOfElementLocated(By.xpath("//div[@id='pg_number']")));

							Thread.sleep(10000);
							WebElement Exportbtn = driver.findElement(By.xpath("//input[@value='Export Results']"));
							wait.until(ExpectedConditions
									.visibilityOfElementLocated(By.xpath("//input[@value='Export Results']")));
							if (Exportbtn.isDisplayed()) {
								System.out.println("Data pull to Health check page is completed");
								getScreenshots(driver, browserName, className, testMethodName,
										"ValidateDataLoadButton" + time, test);
								CSVWriter.ExtentReporting(browserName, className, testMethodName,
										"ValidateDataLoadButton" + time, test, TestScript, TestScript,
										"Validate if Health check Data is loaded as expected",
										"Health check Data should be loaded as expected",
										"Health check Data is loaded as expected", "Pass", "Yes");

							} else {
								getScreenshots(driver, browserName, className, testMethodName,
										"ValidateDataLoadButtonFail" + time, test);
								CSVWriter.ExtentReporting(browserName, className, testMethodName,
										"ValidateDataLoadButton" + time, test, TestScript, TestScript,
										"Validate if Health check Data is loaded as expected",
										"Health check Data should be loaded as expected",
										"Health check Data is not loaded as expected", "Fail", "Yes");

							}
						}
					} catch (Exception load) {

					}
				}

			}

			else {

				getScreenshots(driver, browserName, className, testMethodName, "Validate" + topButton + "Fail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"Validate" + topButton + "Fail" + time, test, TestScript, TestScript,
						"Validate if " + topButton + " is displayed/Clickable as expected",
						topButton + " should be displayed/clickable as expected",
						topButton + " is not displayed/clickable as expected", "Fail", "Yes");

			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "Validate" + topButton + "Exception" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"Validate" + topButton + "Exception" + time, test, TestScript, TestScript,
					"Validate if " + topButton + " is displayed/Clickable as expected",
					topButton + " should be displayed/clickable as expected",
					topButton + " is not displayed/clickable as expected", "Fail", "Yes");

		}

	}

	public void validateHealthCheckmoduleData(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String moduleName, int modulevalue) {

		// WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();

		try {
			// sleep(10000);
			WebElement moduleWebElement = driver.findElement(By.xpath(
					"//div[@id='status_viz_container_outter']//div[text()='" + moduleName + "']//following::div[1]"));

			if (moduleWebElement.isDisplayed()) {

				String moduleValueRetrieved = moduleWebElement.getText();

				System.out.println("The module " + moduleName + " value retrived is = " + moduleValueRetrieved);
				// CSVWriter.ExtentReporting(browserName, className,
				// testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
				// "Validate if "+moduleName+" is displayed", moduleName+" should be displayed",
				// moduleName+" is displayed", "Pass","No");

				int moduleValueToBeValidated = Integer.valueOf(moduleValueRetrieved);

				if (moduleValueToBeValidated == modulevalue) {

					System.out.println("The module " + moduleName + " value validation is passed and the value is = "
							+ moduleValueToBeValidated);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"moduleDataDisplayValueCheck" + time, test, TestScript, TestScript,
							"Validate if " + moduleName + " value is " + modulevalue,
							moduleName + " value should be " + modulevalue,
							moduleName + " value is " + moduleValueToBeValidated, "Pass", "No");

				} else {

					System.out.println("The module " + moduleName + " value validation is failed and the value is = "
							+ moduleValueToBeValidated + " Expected Value is = " + modulevalue);
					getScreenshots(driver, browserName, className, testMethodName,
							"moduleDataDisplayValueCheckFail" + time, test);
					CSVWriter
							.ExtentReporting(browserName, className, testMethodName,
									"moduleDataDisplayValueCheckFail" + time, test, TestScript, TestScript,
									"Validate if " + moduleName + " value is " + modulevalue,
									moduleName + " value should be " + modulevalue, "Expected Value: " + modulevalue
											+ " " + moduleName + " value is " + moduleValueToBeValidated,
									"Fail", "Yes");

				}

			} else {

				System.out.println("The module element is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckFail" + time,
						test, TestScript, TestScript, "Validate if " + moduleName + " is displayed",
						moduleName + " should be  displayed", moduleName + " is not displayed", "Fail", "Yes");

			}

			// Thread.sleep(2000);
			/*
			 * getScreenshots(driver, browserName, className, testMethodName,
			 * "moduleDataDisplayCheck" + time, test);
			 * CSVWriter.ExtentReporting(browserName, className, testMethodName,
			 * "moduleDataDisplayCheck" + time, test, TestScript, TestScript,
			 * "Validate if moduleNames are displayed", moduleName +
			 * " - moduleName should be  displayed", moduleName +
			 * " - module is displayed with Expected value:" + modulevalue, "Pass", "Yes");
			 */
			/*
			 * String panelNameRetrieved =
			 * driver.findElement(By.xpath("//div[@id='summary_panel_1']/div/h2")).getText()
			 * ;
			 * 
			 * System.out.println(" the panel name retrieve is " + panelNameRetrieved);
			 */
		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "moduleDataDisplayCheckException" + time,
					test, TestScript, TestScript, "Validate if moduleNames are displayed",
					"moduleNames should be  displayed", "moduleNames are not displayed", "Fail", "Yes");

		}
	}

	public void ValidateHealthCheckSummaryPanelKeyCount(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript, String xpath, int Hosts) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;

		try {
			// sleep(10000);
			sleep(3000);
			List<WebElement> SummaryTableElements = driver.findElements(By.xpath(xpath + "//table/tbody/tr"));// div[@id='summary_table_1']
			// js.executeScript("arguments[0].scrollIntoView({block:'center'});",
			// SummaryTableElements.get(1));
			int keycount = SummaryTableElements.size();
			System.out.println(keycount);
			if (Hosts > 10) {
				List<WebElement> PageNavigatorCount = driver
						.findElements(By.xpath(xpath + "//div[@class='splunk-view splunk-paginator']//a"));
				int c1 = PageNavigatorCount.size();
				c1 = c1 - 2;
				System.out.println(c1);
				int sum = c1;
				System.out.println(sum);
				for (int i = 1; i < sum; i++) {
					// int count = keycount;
					System.out.println(keycount);
					WebElement PageNavigator = driver.findElement(By
							.xpath(xpath + "//div[@class='splunk-view splunk-paginator']//a[contains(text(),'Next')]"));
					wait.until(ExpectedConditions.elementToBeClickable(PageNavigator));
					PageNavigator.click();
					sleep(5000);
					List<WebElement> SummaryTableElements1 = driver.findElements(By.xpath(xpath + "//table/tbody/tr"));
					int nextpagecount = SummaryTableElements1.size();
					System.out.println(nextpagecount);
					keycount = keycount + nextpagecount;
					System.out.println(keycount);

				}
			}

			if (keycount == Hosts) {
				getScreenshots(driver, browserName, className, testMethodName,
						"ValidateHealthCheckSummaryPanelKeyCount" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"ValidateHealthCheckSummaryPanelKeyCount" + time, test, TestScript, TestScript,
						"Validate if there are " + Hosts, "There  should be " + Hosts + " Hosts",
						"Expected Host Count: " + Hosts + " Available Hosts: " + keycount, "Pass", "Yes");

			} else {

				getScreenshots(driver, browserName, className, testMethodName,
						"ValidateHealthCheckSummaryPanelKeyCountFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName,
						"ValidateHealthCheckSummaryPanelKeyCountFail" + time, test, TestScript, TestScript,
						"Validate if there are " + Hosts, "There  should be " + Hosts + " Hosts",
						"Expected Host Count: " + Hosts + " Available Hosts: " + keycount, "Fail", "Yes");

			}
			/*
			 * Thread.sleep(2000); getScreenshots(driver, browserName, className,
			 * testMethodName, "moduleDataDisplayCheck"+time,test);
			 * CSVWriter.ExtentReporting(browserName, className,
			 * testMethodName,"moduleDataDisplayCheck"+time, test, TestScript, TestScript,
			 * "Validate if moduleNames are displayed",
			 * moduleName+" - moduleName should be  displayed",
			 * moduleName+" - module is displayed with Expected value:"+modulevalue,
			 * "Pass","Yes");
			 */

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName,
					"ValidateHealthCheckSummaryPanelKeyCount" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"ValidateHealthCheckSummaryPanelKeyCount" + time, test, TestScript, TestScript,
					"Validate if there are " + Hosts, "There  should be " + Hosts + " Hosts",
					"The Dashboard doesn't have expected number of host: " + Hosts, "Fail", "Yes");

		}
	}

	public void ValidateHealthCheckDrilldownpanels(ExtentTest test, String browserName, String className,
			String testMethodName, String testScript, String SummaryData, String status, String hostname,
			String instance) throws InterruptedException {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		WebElement Summarytable = driver.findElement(By.xpath("//div[@id='summary_table_1']//table"));
		Thread.sleep(1000);
		js.executeScript("arguments[0].scrollIntoView({block:'center'});", Summarytable);
		Thread.sleep(2000);

		List<WebElement> tableDataElements = driver
				.findElements(By.xpath("//div[@id='summary_table_1']//table/tbody/tr//td[1]"));

		Iterator<WebElement> itr = tableDataElements.iterator();
		boolean isavailable = false;
		while (itr.hasNext()) {

			WebElement currentrow = itr.next();
			String Rowdata = currentrow.getText();
			System.out.println(Rowdata);
			if (Rowdata.contains(SummaryData)) {

				a.moveToElement(currentrow).click().build().perform();
				System.out.println("Given Table Data is Available and clicked");
				isavailable = true;

				// pass
				getScreenshots(driver, browserName, className, testMethodName, "ValidateTopTabledata" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateTopTabledata" + time, test,
						testScript, testScript, "Validate if " + SummaryData + " table data is dispalyed ",
						SummaryData + " table data should be  present",
						"Expected table data: " + SummaryData + " ; is displayed", "Pass", "Yes");

				Thread.sleep(6000);
			}

		}

		if (isavailable) {

			// Validate side drilldown

			WebElement Sidetable = driver.findElement(By.xpath("//div[@id='side_drilldown']"));
			Thread.sleep(5000);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", Sidetable);

			WebElement sideDrillTableHeader = driver.findElement(By.xpath("//div[@id='side_drilldown']//h1"));
			WebElement sideDrillDescriptionTitle = driver.findElement(By.xpath("//div[@id='side_drilldown']//h2[1]"));
			WebElement sideDrillMessageTitle = driver.findElement(By.xpath("//div[@id='side_drilldown']//h2[2]"));

			try {

				wait.until(ExpectedConditions.visibilityOf(sideDrillMessageTitle));
				String sideDrilltableHeader = sideDrillTableHeader.getText();
				String sideDrillDescrip = sideDrillDescriptionTitle.getText();
				String sideDrillMsg = sideDrillMessageTitle.getText();

				System.out.println("Side drill Table Header text is: " + sideDrilltableHeader);
				System.out.println(sideDrillDescrip + " is displayed");
				System.out.println(sideDrillMsg + " is displayed");

				String sideDrillDescriptionpara = driver
						.findElement(By.xpath("//div[@id='side_drilldown']//p[@id='" + sideDrillDescrip + "']"))
						.getText();
				String sideDrillmsgpara = driver
						.findElement(By.xpath("//div[@id='side_drilldown']//p[@id='" + sideDrillMsg + "']")).getText();
				if (!sideDrillmsgpara.isBlank() && !sideDrillDescriptionpara.isBlank()) {

					System.out.println("Description and Message content are displayed");

					// pass
					getScreenshots(driver, browserName, className, testMethodName, "ValidateSideDrillPanel" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateSideDrillPanel" + time,
							test, testScript, testScript,
							"Validate if side drill panel diplays Description and Message content for " + SummaryData,
							"Side drill panel should diplay Description and Message content for " + SummaryData,
							"Expected: Description and Message ; Displayed : " + sideDrillDescrip + " and "
									+ sideDrillMsg,
							"Pass", "Yes");

				} else {
					System.out.println("Description and Message content are not displayed");

					// fail
					getScreenshots(driver, browserName, className, testMethodName, "ValidateSideDrillPanelFail" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"ValidateSideDrillPanelFail" + time, test, testScript, testScript,
							"Validate if side drill panel diplays Description and Message content for " + SummaryData,
							"Side drill panel should diplay Description and Message content for " + SummaryData,
							"Expected: Description and Message ; Displayed : " + sideDrillDescrip + " and "
									+ sideDrillMsg,
							"Fail", "Yes");
				}

			} catch (Exception exception) {

				System.out.println("Exception thrown while validating side drill panel content");
				// Fail
				getScreenshots(driver, browserName, className, testMethodName, "SideDrillPanelFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "SideDrillPanelFail" + time, test,
						testScript, testScript, "Validate if " + SummaryData + " Side drill panel details",
						SummaryData + " Side drill panel data should be validated",
						"Side drill panel validation is failed for " + SummaryData, "Fail", "Yes");

			}

			// Validate Bottom drilldown

			try {
				WebElement bottomtable = driver.findElement(By.xpath("//div[@id='drilldown_table_1']//table"));
				Thread.sleep(2000);
				js.executeScript("arguments[0].scrollIntoView({block:'center'});", bottomtable);

				WebElement tableStatus = driver
						.findElement(By.xpath("//div[@id='drilldown_table_1']//table//tr//td[1]"));
				WebElement tableHost = driver.findElement(By.xpath("//div[@id='drilldown_table_1']//table//tr//td[2]"));
				WebElement tableInstance = driver
						.findElement(By.xpath("//div[@id='drilldown_table_1']//table//tr//td[3]"));
				WebElement tableMetricValue = driver
						.findElement(By.xpath("//div[@id='drilldown_table_1']//table//tr//td[5]"));

				// Status
				String Statusclassname = tableStatus.getAttribute("class");
				System.out.println(Statusclassname);
				if (Statusclassname.contains(status)) {
					System.out.println(Statusclassname + " is Displayed as expected");
					// Pass

					getScreenshots(driver, browserName, className, testMethodName, "DrillMetricStatus" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "DrillMetricStatus" + time, test,
							testScript, testScript,
							"Validate if drilldown " + SummaryData + " has metric Status  " + status,
							SummaryData + " Metric Status should be  " + status, "Expected Metric Status for drilldown "
									+ SummaryData + ": " + status + " ; Displayed Status: " + Statusclassname,
							"Pass", "Yes");

				} else {
					System.out.println(Statusclassname + " is Displayed and Expected is " + status);

					// Fail
					getScreenshots(driver, browserName, className, testMethodName, "DrillMetricStatusFail" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "DrillMetricStatusFail" + time,
							test, testScript, testScript,
							"Validate if drilldown " + SummaryData + " has metric Status  " + status,
							SummaryData + " Metric Status should be  " + status, "Expected Metric Status for drilldown "
									+ SummaryData + ": " + status + " ; Displayed Status: " + Statusclassname,
							"Fail", "Yes");
				}

				// Host
				String TextHost = tableHost.getText();
				System.out.println(TextHost);
				if (TextHost.contains(hostname)) {
					System.out.println(TextHost + " is Displayed as expected");
					// pass
					// getScreenshots(driver, browserName, className, testMethodName,
					// "DrillDownHostName" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "DrillDownHostName" + time, test,
							testScript, testScript,
							"Validate if " + SummaryData + " drilldown has Host name " + hostname,
							SummaryData + " drilldown Host name should be  " + hostname,
							"Expected Host name for drilldown " + SummaryData + ": " + hostname
									+ " ; Displayed Host name: " + TextHost,
							"Pass", "No");

				} else {

					System.out.println(TextHost + " is Displayed and Expected is " + hostname);

					getScreenshots(driver, browserName, className, testMethodName, "DrillDownHostNameFail" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "DrillDownHostNameFail" + time,
							test, testScript, testScript,
							"Validate if " + SummaryData + " drilldown has Host name " + hostname,
							SummaryData + " drilldown Host name should be  " + hostname,
							"Expected Host name for drilldown " + SummaryData + ": " + hostname
									+ " ; Displayed Host name: " + TextHost,
							"Fail", "Yes");
				}

				// Instance
				String TextInstance = tableInstance.getText();
				System.out.println(TextInstance);
				if (TextInstance.contains(instance)) {
					System.out.println(TextInstance + " is Displayed as expected");
					// pass
					// getScreenshots(driver, browserName, className, testMethodName,
					// "DrillDownInstance" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "DrillDownInstance" + time, test,
							testScript, testScript,
							"Validate if " + SummaryData + " drilldown has Instance value " + instance,
							SummaryData + " drilldown Instance value should be  " + instance,
							"Expected Instance value for drilldown " + SummaryData + ": " + instance
									+ " ; Displayed Instance value: " + TextInstance,
							"Pass", "No");

				} else {

					System.out.println(TextInstance + " is Displayed and Expected is " + instance);

					// Fail
					getScreenshots(driver, browserName, className, testMethodName, "DrillDownInstanceFail" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "DrillDownInstanceFail" + time,
							test, testScript, testScript,
							"Validate if " + SummaryData + " drilldown has Instance value " + instance,
							SummaryData + " drilldown Instance value should be  " + instance,
							"Expected Instance value for drilldown " + SummaryData + ": " + instance
									+ " ; Displayed Instance value: " + TextInstance,
							"Fail", "Yes");
				}

				// Metric value
				/*
				 * String TextMetricvalue= tableMetricValue.getText();
				 * System.out.println(TextMetricvalue);
				 * if(TextMetricvalue.contains(metricvalue)) {
				 * System.out.println(TextMetricvalue+" is Displayed as expected"); //pass
				 * //getScreenshots(driver, browserName, className, testMethodName,
				 * "DrillDownMetricValue" + time, test); CSVWriter.ExtentReporting(browserName,
				 * className, testMethodName, "DrillDownMetricValue" + time, test, testScript,
				 * testScript, "Validate if " + SummaryData + " drilldown has Metric value " +
				 * metricvalue, SummaryData + " drilldown Metric value should be  " +
				 * metricvalue, "Expected Metric value for drilldown " + SummaryData + ": " +
				 * metricvalue + " ; Displayed Metric value: " + TextMetricvalue, "Pass", "No");
				 * 
				 * }else {
				 * 
				 * System.out.println(TextMetricvalue+" is Displayed and Expected is "
				 * +metricvalue);
				 * 
				 * //Fail getScreenshots(driver, browserName, className, testMethodName,
				 * "DrillDownMetricFail" + time, test); CSVWriter.ExtentReporting(browserName,
				 * className, testMethodName, "DrillDownMetricFail" + time, test, testScript,
				 * testScript, "Validate if " + SummaryData + " drilldown has Metric value " +
				 * metricvalue, SummaryData + " drilldown Metric value should be  " +
				 * metricvalue, "Expected Metric value for drilldown " + SummaryData + ": " +
				 * metricvalue + " ; Displayed Metric value: " + TextMetricvalue, "Fail",
				 * "Yes"); }
				 * 
				 */

			} catch (Exception bottompanel) {

				System.out.println("Exception thrown while validating botton drilldown table content");
				// Fail

				getScreenshots(driver, browserName, className, testMethodName, "DrillDownPanelFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "DrillDownPanelFail" + time, test,
						testScript, testScript, "Validate if " + SummaryData + " drilldown panel details",
						SummaryData + " drilldown panel data should be validated",
						"Drill down panel validation is failed for " + SummaryData, "Fail", "Yes");

			}

		} else {
			System.out.println("Given Table Data not found.");

			// fail
			getScreenshots(driver, browserName, className, testMethodName, "ValidateTopTabledataFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateTopTabledataFail" + time, test,
					testScript, testScript, "Validate if " + SummaryData + " table data is dispalyed ",
					SummaryData + " table data should be  present",
					"Expected table data: " + SummaryData + " ; is not displayed", "Fail", "Yes");

		}

	}

	public void ValidateHealthCheckPanelsReset(ExtentTest test, String browserName, String className,
			String testMethodName, String TestScript) {
		// TODO Auto-generated method stub

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		String topButton = "Reset";

		try {

			WebElement clicktopbtn = driver.findElement(By.xpath("//input[@value='" + topButton + "']"));

			a.moveToElement(clicktopbtn).click().build().perform();
			Thread.sleep(10000);

			WebElement zeropercent = driver.findElement(By.xpath("//div[@id='pg_number']"));
			// System.out.println(topButton+"button is visible");
			if (zeropercent.isDisplayed()) {

				getScreenshots(driver, browserName, className, testMethodName, "ValidateResetDashboard" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateResetDashboard" + time, test,
						TestScript, TestScript,
						"Validate if " + topButton + " is clicked and panels have been reseted as expected",
						topButton + " should be clicked and panels have been reseted as expected",
						topButton + " is clicked and panels have been reseted as expected", "Pass", "Yes");
			}
		} catch (Exception panelreset) {

			getScreenshots(driver, browserName, className, testMethodName, "Validate" + topButton + "Button" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "Validate" + topButton + "Button" + time,
					test, TestScript, TestScript,
					"Validate if " + topButton + " is clicked and panels have been reseted as expected",
					topButton + " should be clicked and panels have been reseted as expected",
					topButton + " is not clicked and panels have not been reseted", "Fail", "Yes");

		}

	}

	public void CheckHostMetricsToDisplay(ExtentTest test, String browserName, String className, String testMethodName,
			String testScript, String metrics) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {
			List<WebElement> checkedMetrics = driver
					.findElements(By.xpath("//div[contains(@id,'fieldset')]//button[@data-selected='true']"));
			System.out.println("No of metrics was Selected: " + checkedMetrics.size());
			Iterator<WebElement> checkedItr = checkedMetrics.iterator();
			while (checkedItr.hasNext()) {

				a.moveToElement(checkedItr.next()).click().build().perform();
				sleep(4000);
			}

		} catch (Exception checkd) {
			System.out.println("None of the Metrics was selected.");
		}

		try {
			WebElement metricsXpath = driver.findElement(
					By.xpath("//div[contains(@id,'fieldset')]//label[text()='" + metrics + "']//..//button"));
			// String metricsStatus = metricsXpath.getAttribute("data-selected");
			// System.out.println(metricsStatus);
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", metricsXpath);

			sleep(2000);
			a.moveToElement(metricsXpath).click().build().perform();
			System.out.println(metrics + " is selected from Host Metrics.");
			// pass
			getScreenshots(driver, browserName, className, testMethodName, "Select" + metrics + "Metrics" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "Select" + metrics + "Metrics" + time,
					test, testScript, testScript, "Select " + metrics + " from filter section as expected",
					metrics + " should be Selected from filter section and panels should be loaded",
					metrics + " is Selected from filter section and panels will be loaded", "Pass", "Yes");

			sleep(4000);

		} catch (Exception exp) {
			System.out.println("Error while try to select '" + metrics + "' Host Metrics");
			// fail
			getScreenshots(driver, browserName, className, testMethodName, "Select" + metrics + "MetricsFail" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "Select" + metrics + "MetricsFail" + time,
					test, testScript, testScript, "Select " + metrics + " from filter section as expected",
					metrics + " should be Selected from filter section and panels should be loaded",
					metrics + " is not Selected from filter section and panels will not be loaded", "Fail", "Yes");

		}
	}

	public void ValidateSingleValuePanel(ExtentTest test, String browserName, String className, String testMethodName,
			String testScript, String panelHeader) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		sleep(4000);

		try {
			WebElement headerXpath = driver.findElement(By.xpath("//h2[text()='" + panelHeader + "']"));
			// String metricsStatus = metricsXpath.getAttribute("data-selected");
			// System.out.println(metricsStatus);
			a.moveToElement(headerXpath).build().perform();
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", headerXpath);
			System.out.println("Given " + panelHeader + " panel header is present.");
			// pass
			getScreenshots(driver, browserName, className, testMethodName, "ValidateValuePanelHeader" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateValuePanelHeader" + time, test,
					testScript, testScript, "Validate " + panelHeader + " panel header is present",
					panelHeader + " panel should be present and header should match",
					panelHeader + " panel is visible and header is matching", "Pass", "Yes");

			try {

				WebElement svalrXpath = driver.findElement(By.xpath("//h2[text()='" + panelHeader + "']//..//h1"));
				String sval = svalrXpath.getText();
				System.out.println(panelHeader + " panel has single value: " + sval);
				// pass
				getScreenshots(driver, browserName, className, testMethodName, "ValidatePanelSingleValue" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePanelSingleValue" + time,
						test, testScript, testScript, "Validate " + panelHeader + " panel Single value is present",
						panelHeader + " panel should have single value",
						panelHeader + " panel have single value as " + sval, "Pass", "Yes");

			} catch (Exception val) {
				System.out.println("Single value validation failed for '" + panelHeader + "' panel");
				// fail
				getScreenshots(driver, browserName, className, testMethodName, "ValidatePanelSingleValueFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePanelSingleValueFail" + time,
						test, testScript, testScript, "Validate " + panelHeader + " panel Single value is present",
						panelHeader + " panel should have single value",
						panelHeader + " panel is not having Single value", "Fail", "Yes");
			}

		} catch (Exception exp) {
			System.out.println("Given " + panelHeader + " panel is not found.");
			// fail
			getScreenshots(driver, browserName, className, testMethodName, "ValidateValuePanelHeaderFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateValuePanelHeaderFail" + time,
					test, testScript, testScript, "Validate " + panelHeader + " panel header is present",
					panelHeader + " panel should be present and header should match",
					panelHeader + " panel is not found and Single value validation got blocked", "Fail", "Yes");

		}

	}

	public void ValidateLineGraphPanel(ExtentTest test, String browserName, String className, String testMethodName,
			String testScript, String panelHeader) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		sleep(4000);

		try {
			WebElement headerXpath = driver.findElement(By.xpath("//h2[text()='" + panelHeader + "']"));
			// String metricsStatus = metricsXpath.getAttribute("data-selected");
			// System.out.println(metricsStatus);
			a.moveToElement(headerXpath).click().build().perform();
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", headerXpath);
			System.out.println("Given " + panelHeader + " panel header is present.");
			// pass
			getScreenshots(driver, browserName, className, testMethodName, "ValidateGraphPanelHeader" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateGraphPanelHeader" + time, test,
					testScript, testScript, "Validate " + panelHeader + " panel header is present",
					panelHeader + " panel should be present and header should match",
					panelHeader + " panel is visible and header is matching", "Pass", "Yes");

			try {

				// WebElement graphXpath =
				// driver.findElement(By.xpath("//h2[text()='"+panelHeader+"']//..//*[name()='svg'
				// and @class='highcharts-root']//*[name()='g' and
				// @class='highcharts-series-group']"));
				WebElement graphXpath = driver.findElement(
						By.xpath("//h2[text()='" + panelHeader + "']//..//div[@class='panel-element-row'][last()]"));

				a.moveToElement(graphXpath).build().perform();
				a.moveByOffset(5, 0).perform();
				sleep(2000);
				try {
					WebElement graphTooltip = driver.findElement(By
							.xpath("//*[text()='" + panelHeader + "']//..//table[@class='highcharts-tooltip']//tbody"));
					System.out.println(panelHeader + "- Line graph Tool tip values are:\n" + graphTooltip.getText());
					// pass
					getScreenshots(driver, browserName, className, testMethodName, "ValidatePanelGraph" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePanelGraph" + time, test,
							testScript, testScript, "Validate " + panelHeader + " panel graph content",
							panelHeader + " panel should have line graph and should be clickable",
							panelHeader + " panel have line graph and clickable", "Pass", "Yes");

				} catch (Exception val) {
					System.out.println(panelHeader + "- Line graph tooltip is not found");
					// fail
					getScreenshots(driver, browserName, className, testMethodName, "ValidatePanelGraphFail" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePanelGraphFail" + time,
							test, testScript, testScript, "Validate " + panelHeader + " panel graph content",
							panelHeader + " panel should have line graph and validate by clicking",
							panelHeader + " panel graph content is not clickable and got failed with an error", "Fail",
							"Yes");
				}

			} catch (Exception val) {
				System.out.println("Graph validation is getting failed for " + panelHeader + "' panel");
				// fail
				getScreenshots(driver, browserName, className, testMethodName, "ValidatePanelGraphFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePanelGraphFail" + time, test,
						testScript, testScript, "Validate " + panelHeader + " panel graph content",
						panelHeader + " panel should have line graph and validate by clicking",
						panelHeader + " panel graph validation got failed with an error and graph might not be present",
						"Fail", "Yes");
			}

		} catch (Exception exp) {
			System.out.println("Given " + panelHeader + " panel is not found.");
			// fail
			getScreenshots(driver, browserName, className, testMethodName, "ValidateGraphPanelHeaderFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateGraphPanelHeaderFail" + time,
					test, testScript, testScript, "Validate " + panelHeader + " panel header is present",
					panelHeader + " panel should be present and header should match",
					panelHeader + " panel is not found and graph validation got blocked", "Fail", "Yes");

		}

	}

	public void ValidateHostMetricsTableData(ExtentTest test, String browserName, String className,
			String testMethodName, String testScript, String panelHeader, int expTableRows) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		sleep(2000);

		try {

			WebElement headerXpath = driver.findElement(By.xpath("//*[text()='" + panelHeader + "']"));
			// String metricsStatus = metricsXpath.getAttribute("data-selected");
			// System.out.println(metricsStatus);
			a.moveToElement(headerXpath).build().perform();
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", headerXpath);
			sleep(5000);
			System.out.println("Given " + panelHeader + " panel header is present.");
			// pass
			getScreenshots(driver, browserName, className, testMethodName, "ValidateTablePanelHeader" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateTablePanelHeader" + time, test,
					testScript, testScript, "Validate " + panelHeader + " panel header is present",
					panelHeader + " panel should be present and header should match",
					panelHeader + " panel is visible and header is matching", "Pass", "Yes");

			try {

				List<WebElement> tableRows = driver
						.findElements(By.xpath("//*[text()='" + panelHeader + "']//..//..//table//tbody//tr"));
				int actTablerows = tableRows.size();
				if (actTablerows == expTableRows) {
					System.out.println("[ Pass ] Getting expected table row count:" + actTablerows);
					// pass
					getScreenshots(driver, browserName, className, testMethodName, "ValidateTablerowCount" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateTablerowCount" + time,
							test, testScript, testScript, "Validate " + panelHeader + " panel table data",
							panelHeader + " panel should match expected table row count",
							panelHeader + " panel row count is matching expected value: " + expTableRows, "Pass",
							"Yes");

				} else {
					System.out.println(
							"[ Fail ] expected table row count:" + expTableRows + ", But Actual is: " + actTablerows);
					// fail
					getScreenshots(driver, browserName, className, testMethodName, "ValidateTablerowCountFail" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"ValidateTablerowCountFail" + time, test, testScript, testScript,
							"Validate " + panelHeader + " panel table data",
							panelHeader + " panel should match expected table row count",
							panelHeader + " panel row count is not matching the expected value:" + expTableRows
									+ ". But Actual:" + actTablerows,
							"Fail", "Yes");

				}

			} catch (Exception val) {
				System.out.println("Table data validation is getting failed for " + panelHeader + "' panel");
				// fail
				getScreenshots(driver, browserName, className, testMethodName, "ValidatePaneltableFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePaneltableFail" + time, test,
						testScript, testScript, "Validate " + panelHeader + " panel table data",
						panelHeader + " panel should have table data",
						panelHeader + " panel table data validation got failed with an error", "Fail", "Yes");

			}

		} catch (Exception exp) {
			System.out.println("Given " + panelHeader + " panel is not found.");
			// fail
			getScreenshots(driver, browserName, className, testMethodName, "ValidatetablePanelHeaderFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatetablePanelHeaderFail" + time,
					test, testScript, testScript, "Validate " + panelHeader + " panel header is present",
					panelHeader + " panel should be present and header should match",
					panelHeader + " panel is not found and table data validation got blocked", "Fail", "Yes");

		}

	}

	public void SelectValuesfromDropdown(ExtentTest test, String browserName, String className, String testMethodName,
			String testScript, WebElement fieldXpath, String field, String value, Boolean clear) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		sleep(2000);

		try {
			// WebElement fieldXpath =
			// driver.findElement(By.xpath("//div[contains(@id,'fieldset')]//label[text()='"+field+"']//..//button"));
			// String metricsStatus = metricsXpath.getAttribute("data-selected");
			// System.out.println(metricsStatus);

			try {
				if (clear) {
					WebElement removebtn = driver.findElement(By.xpath("//div[contains(@id,'fieldset')]//label[text()='"
							+ field + "']//..//button//*[name()='svg' and @aria-label='Remove']"));
					removebtn.click();
					System.out.println(field + " field is cleared");
					sleep(2000);
				}
			} catch (Exception remv) {
				// test
			}

			js.executeScript("arguments[0].scrollIntoView({block:'center'});", fieldXpath);
			a.moveToElement(fieldXpath).click().build().perform();
			sleep(2000);
			WebElement valueXpath = driver
					.findElement(By.xpath("//div[@data-test='popover']//button//*[contains(text(),'" + value + "')]"));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", valueXpath);
			a.moveToElement(valueXpath).click().build().perform();
			System.out.println(value + " value is selected from " + field + " dropdown.");
			// pass
			getScreenshots(driver, browserName, className, testMethodName,
					"Select" + value + "from" + field + "dropdown" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"Select" + value + "from" + field + "dropdown" + time, test, testScript, testScript,
					"Select " + value + " from" + field + " filter dropdown",
					value + " dropdown values should be selected from " + field,
					value + " dropdown values is selected from " + field, "Pass", "Yes");

			sleep(4000);
		} catch (Exception exp) {
			System.out.println("Error while try to click '" + field + "' Filter field.");
			// fail

			getScreenshots(driver, browserName, className, testMethodName,
					"Select" + value + "from" + field + "dropdownFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName,
					"Select" + value + "from" + field + "dropdownFail" + time, test, testScript, testScript,
					"Select " + value + " from" + field + " filter dropdown",
					value + " dropdown values should be selected from " + field,
					value + " dropdown values is not selected from " + field, "Fail", "Yes");

		}

	}

	public void CheckHostOnlineStatus(ExtentTest test, String browserName, String className, String testMethodName,
			String testScript, String panelHeader, String expStatus) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		// Actions a = new Actions(driver);
		sleep(2000);

		try {
			WebElement statusXpath = driver.findElement(By.xpath("//h2[text()='" + panelHeader
					+ "']//..//*[name()='g' and @class='single-result-group']//*[name()='text']"));
			wait.until(ExpectedConditions.elementToBeClickable(statusXpath));
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", statusXpath);
			sleep(2000);
			String actStatus = statusXpath.getText();
			if (actStatus.equalsIgnoreCase(expStatus)) {
				System.out.println(" [ Pass ] Host ststus is: " + actStatus);
				// pass
				getScreenshots(driver, browserName, className, testMethodName, "ValidateHostOnlineStatus" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateHostOnlineStatus" + time,
						test, testScript, testScript, "Validate " + panelHeader + " panel online status",
						panelHeader + " panel Host should have " + expStatus + " status",
						panelHeader + " panel Host status is matching expected status: " + expStatus, "Pass", "Yes");

			} else {
				System.out.println(" [ Fail ] Host ststus is: " + actStatus + ". But Expected Status is: " + expStatus);
				// Fail
				getScreenshots(driver, browserName, className, testMethodName, "ValidateHostStatusFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateHostStatusFail" + time, test,
						testScript, testScript, "Validate " + panelHeader + " panel online status",
						panelHeader + " panel Host should have " + expStatus + " status",
						panelHeader + " panel Host status is not matching expected status: " + expStatus
								+ ". But Actual Status is: " + actStatus,
						"Fail", "Yes");
			}

		} catch (Exception online) {
			System.out.println("Error while try to get '" + panelHeader + "' online status.");
			// fail
			getScreenshots(driver, browserName, className, testMethodName, "ValidateHostOnlineStatusFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateHostOnlineStatusFail" + time,
					test, testScript, testScript, "Validate " + panelHeader + " panel online status",
					panelHeader + " panel Host should have " + expStatus + " status",
					panelHeader + " panel is not found and Host Online status validation got blocked", "Fail", "Yes");

		}

	}

	public void ValidateLineGraphPanelWithFieldSelect(ExtentTest test, String browserName, String className,
			String testMethodName, String testScript, String panelHeader, String[] filters) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);
		sleep(4000);

		try {
			WebElement headerXpath = driver.findElement(By.xpath("//div[@id='" + panelHeader + "']"));
			// String metricsStatus = metricsXpath.getAttribute("data-selected");
			// System.out.println(metricsStatus);
			a.moveToElement(headerXpath).click().build().perform();
			js.executeScript("arguments[0].scrollIntoView({block:'center'});", headerXpath);
			System.out.println("Given " + panelHeader + " panel header is present.");
			// pass
			getScreenshots(driver, browserName, className, testMethodName, "ValidateGraphPanelHeader" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateGraphPanelHeader" + time, test,
					testScript, testScript, "Validate " + panelHeader + " panel header is present",
					panelHeader + " panel should be present", panelHeader + " panel is visible", "Pass", "Yes");

			// Select panel filter fields

			int j = 0;
			System.out.println(filters.length);
			while (j < filters.length) {

				String i = filters[j];
				System.out.println("Current filter " + i);

				if (i.equalsIgnoreCase("Object") || i.equalsIgnoreCase("Counter") || i.equalsIgnoreCase("Metric Label")
						|| (i.equalsIgnoreCase("Instance") && className.contains("MsSql"))) {

					String field = i;
					driver.findElement(By.xpath(
							"//div[@id='" + panelHeader + "']//label[text()='" + i + "']//..//*[@data-test='select']"))
							.click();
					sleep(2000);
					WebElement valueXpath = driver
							.findElement(By.xpath("(//div[@data-test='popover']//button//*[text()])[1]"));
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", valueXpath);
					String value = valueXpath.getText();
					a.moveToElement(valueXpath).click().build().perform();
					System.out.println(value + " value is selected from " + field + " dropdown.");
					// pass
					getScreenshots(driver, browserName, className, testMethodName,
							"Selectvaluefrom" + field + "dropdown" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"Selectvaluefrom" + field + "dropdown" + time, test, testScript, testScript,
							"Select " + value + " from" + field + " filter dropdown",
							value + " dropdown values should be selected from " + field,
							value + " dropdown values is selected from " + field, "Pass", "Yes");

				} else if (i.equalsIgnoreCase("Instance")) {

					String field = i;
					driver.findElement(
							By.xpath("//div[@id='" + panelHeader + "']//label[text()='" + i + "']//..//input")).click();
					sleep(2000);
					WebElement valueXpath = driver
							.findElement(By.xpath("(//div[@data-test='popover']//button//*[text()])[1]"));
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", valueXpath);
					String value = valueXpath.getText();
					a.moveToElement(valueXpath).click().build().perform();
					System.out.println(value + " value is selected from " + field + " dropdown.");
					// pass
					getScreenshots(driver, browserName, className, testMethodName,
							"Selectvaluefrom" + field + "dropdown" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"Selectvaluefrom" + field + "dropdown" + time, test, testScript, testScript,
							"Select " + value + " from" + field + " filter dropdown",
							value + " dropdown values should be selected from " + field,
							value + " dropdown values is selected from " + field, "Pass", "Yes");

				} else {

					// fail
					getScreenshots(driver, browserName, className, testMethodName,
							"Selectvalue" + i + "dropdownfail" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"Select value from" + i + "dropdown" + time, test, testScript, testScript,
							"Select value from" + i + " filter dropdown",
							"value dropdown values should be selected from " + i, i + " filed is not found", "Fail",
							"Yes");

				}
				j++;

			}

			try {

				// WebElement graphXpath =
				// driver.findElement(By.xpath("//h2[text()='"+panelHeader+"']//..//*[name()='svg'
				// and @class='highcharts-root']//*[name()='g' and
				// @class='highcharts-series-group']"));
				WebElement graphXpath = driver.findElement(
						By.xpath("//div[@id='" + panelHeader + "']//div[@class='panel-element-row'][last()]"));

				a.moveToElement(graphXpath).build().perform();
				a.moveByOffset(5, 0).perform();
				sleep(2000);
				try {
					WebElement graphTooltip = driver.findElement(
							By.xpath("//*[@id='" + panelHeader + "']//table[@class='highcharts-tooltip']//tbody"));
					System.out.println(panelHeader + "- Line graph Tool tip values are:\n" + graphTooltip.getText());
					// pass
					getScreenshots(driver, browserName, className, testMethodName, "ValidatePanelGraph" + time, test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePanelGraph" + time, test,
							testScript, testScript, "Validate " + panelHeader + " panel graph content",
							panelHeader + " panel should have line graph and should be clickable",
							panelHeader + " panel have line graph and clickable", "Pass", "Yes");

				} catch (Exception val) {
					System.out.println(panelHeader + "- Line graph tooltip is not found");
					// fail
					getScreenshots(driver, browserName, className, testMethodName, "ValidatePanelGraphFail" + time,
							test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePanelGraphFail" + time,
							test, testScript, testScript, "Validate " + panelHeader + " panel graph content",
							panelHeader + " panel should have line graph and validate by clicking",
							panelHeader + " panel graph content is not clickable and got failed with an error", "Fail",
							"Yes");
				}

			} catch (Exception val) {
				System.out.println("Graph validation is getting failed for " + panelHeader + "' panel");
				// fail
				getScreenshots(driver, browserName, className, testMethodName, "ValidatePanelGraphFail" + time, test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidatePanelGraphFail" + time, test,
						testScript, testScript, "Validate " + panelHeader + " panel graph content",
						panelHeader + " panel should have line graph and validate by clicking",
						panelHeader + " panel graph validation got failed with an error and graph might not be present",
						"Fail", "Yes");
			}

		} catch (Exception exp) {
			System.out.println("Given " + panelHeader + " panel is not found.");
			// fail
			getScreenshots(driver, browserName, className, testMethodName, "ValidateGraphPanelFail" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ValidateGraphPanelFail" + time, test,
					testScript, testScript, "Validate " + panelHeader + " panel is present",
					panelHeader + " panel should be present",
					panelHeader + " panel is not found and graph validation got blocked", "Fail", "Yes");

		}

	}

	public void RemoveSelectedKey(ExtentTest test, String browserName, String className, String testMethodName,
			String testScript, String path, String type, String key) {

		try {
			if (type.equalsIgnoreCase("remove")) {

				Actions a = new Actions(driver);

				a.moveToElement(driver.findElement(By.xpath(path))).perform();
				sleep(2000);
				a.moveToElement(driver.findElement(By.xpath(path + "//div[text()='" + key + "']"))).click().build()
						.perform();
				sleep(2000);
			}

		} catch (Exception rem) {
			System.out.println("Error while try to remove " + key);
		}

	}
	
	
	public void TransactionDataDisplayCheck(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String TransactionName, int TransactionValue) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();

		try {
			
			WebElement moduleWebElement = driver.findElement(By.xpath("(//div//*[text() = '"+TransactionName+"']//following::*[name()='g' and @class='svg-label'])[1]"));

			if (moduleWebElement.isDisplayed()) {

				String moduleValueRetrieved = moduleWebElement.getText();

				System.out.println("The Transaction " + TransactionName + " value retrived is = " + moduleValueRetrieved);
				

				int moduleValueToBeValidated = Integer.valueOf(moduleValueRetrieved);

				if (moduleValueToBeValidated == TransactionValue) {

					System.out.println("The Transaction " + TransactionName + " value validation is passed and the value is = "
							+ moduleValueToBeValidated);
					CSVWriter.ExtentReporting(browserName, className, testMethodName,
							"TransactionDataDisplayValueCheck" + time, test, TestScript, TestScript,
							"Validate if " + TransactionName + " value is " + TransactionValue,
							TransactionName + " value should be " + TransactionValue,
							TransactionName + " value is " + moduleValueToBeValidated, "Pass", "No");

				} else {

					System.out.println("The Transaction " + TransactionName + " value validation is failed and the value is = "
							+ moduleValueToBeValidated);
					getScreenshots(driver, browserName, className, testMethodName,
							"TransactionDataDisplayValueCheckFail" + time, test);
					CSVWriter
							.ExtentReporting(browserName, className, testMethodName,
									"TransactionDataDisplayValueCheckFail" + time, test, TestScript, TestScript,
									"Validate if " + TransactionName + " value is " + TransactionValue,
									TransactionName + " value should be " + TransactionValue, "Expected Value: " + TransactionValue
											+ " " + TransactionName + " value is " + moduleValueToBeValidated,
									"Fail", "Yes");

				}

			} else {

				System.out.println("The Transaction element is not displayed.");
				getScreenshots(driver, browserName, className, testMethodName, "TransactionDataDisplayCheckFail" + time,
						test);
				CSVWriter.ExtentReporting(browserName, className, testMethodName, "TransactionDataDisplayCheckFail" + time,
						test, TestScript, TestScript, "Validate if " + TransactionName + " is displayed",
						TransactionName + " should be  displayed", TransactionName + " is not displayed", "Fail", "Yes");

			}

			// Thread.sleep(2000);
			getScreenshots(driver, browserName, className, testMethodName, "TransactionDataDisplayCheck" + time, test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "TransactionDataDisplayCheck" + time, test,
					TestScript, TestScript, "Validate if TransactionNames are displayed",
					TransactionName + " - TransactionName should be  displayed",
					TransactionName + " - Transaction is displayed with Expected value:" + TransactionValue, "Pass", "Yes");
			
		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "TransactionDataDisplayCheckException" + time,
					test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "TransactionDataDisplayCheckException" + time,
					test, TestScript, TestScript, "Validate if TransactionNames are displayed",
					"TransactionNames should be  displayed", "TransactionNames are not displayed", "Fail", "Yes");

		}
	}

	public void VisibilityOfElementCheck(ExtentTest test, String browserName, String className, String testMethodName,
			String testScript, String tableID) {
		// TODO Auto-generated method stub
		
		try {
			WebElement ProgressBar = driver.findElement(By.xpath("//div[@id='"+tableID+"']//div[@class='progress-bar shared-progressbar']//*[@class='visuallyhidden' and @role='status']"));
			while(ProgressBar.isDisplayed()){
				System.out.println("Progress bar is visible...");
				sleep(5000);
				
			}
			System.out.println("Progress bar lood ended");
			
		}catch(Exception exp) {
			System.out.println("Error while validating Progress bar"+exp.getMessage());
			
		}
		
		
		
		
	}
	
	
	public void VisibilityOfInfoBoxCheck(ExtentTest test, String browserName, String className, String testMethodName,
			String testScript, String tableID) {
		// TODO Auto-generated method stub
		
		try {
		    sleep(3000);
		    try {
		    	
			WebElement ProgressBar = driver.findElement(By.xpath("//*[@id='"+tableID+"']//div[@class='alert alert-info']"));
			while(ProgressBar.isDisplayed()){
				//System.out.println("Waiting for data...");
				sleep(5000);
				//List<WebElement> infoBox =driver.findElements(By.xpath("//div[@class='alert alert-info']"));
		    	//System.out.println("Number of Alert box"+infoBox.size());
			}
		    }catch(Exception excep) {
		    	System.out.println("Waiting for data -Alert box should have gone");
		    }
			System.out.println("Waiting for data validation ended");
			
		}catch(Exception exp) {
			//System.out.println("Error while validating Waiting for data"+exp.getMessage());
			
		}
		
		
		
		
	}

	/*
	public void ClickButtonToExpand(ExtentTest test, String browserName, String className, String testMethodName,
			String TestScript, String button, String tableHeader, String ExpandMinimise) {
		// TODO Auto-generated method stub
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		String time = um.timestamp();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Actions a = new Actions(driver);

		try {

			WebElement dropdowntxt = driver.findElement(By.xpath("//div[@class='toggle_filters_label']"));
			String text = dropdowntxt.getText();

			if (filter.equalsIgnoreCase("Show Filters")) {
				if (text.equalsIgnoreCase("Hide Filters")) {
					System.out.println("Show filters is already opened");
					getScreenshots(driver, browserName, className, testMethodName, "SelectShowFilters", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectShowFilters", test,
							TestScript, TestScript, "Validate if show filters is Selected",
							"Show filters should be  selected  ",
							" Show filters is Selected under and filter options are displayed", "Pass", "Yes");

				} else {
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", dropdowntxt);
					wait.until(ExpectedConditions.visibilityOf(dropdowntxt));
					wait.until(ExpectedConditions.elementToBeClickable(dropdowntxt));
					ShowFilters.click();
					sleep(3000);
					String text2 = ShowFilters.getText();
					System.out.println(text2);
					wait.until(ExpectedConditions.textToBePresentInElement(ShowFilters, "Hide Filters"));
					WebElement TechnicalDetails = driver
							.findElement(By.xpath("//span[text()='Filter Technical Details']"));
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", TechnicalDetails);
					wait.until(ExpectedConditions.visibilityOf(TechnicalDetails));
					getScreenshots(driver, browserName, className, testMethodName, "SelectShowFilters", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectShowFilters", test,
							TestScript, TestScript, "Validate if show filters is Selected",
							"Show filters should be  selected  ",
							" Show filters is Selected under and filter options are displayed", "Pass", "Yes");

				}
			} else if (filter.equalsIgnoreCase("Hide Filters")) {
				if (text.equalsIgnoreCase("Show Filters")) {
					System.out.println("Show filters is already Hidden");
					getScreenshots(driver, browserName, className, testMethodName, "SelectShowFiltersHide", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectShowFiltersHide", test,
							TestScript, TestScript, "Validate if show filters is Hidden",
							"Show filters should be  hidden ",
							" Show filters is hidden under and filter options are not displayed", "Pass", "Yes");

				} else {
					js.executeScript("arguments[0].scrollIntoView({block:'center'});", ShowFilters);
					wait.until(ExpectedConditions.visibilityOf(ShowFilters));
					wait.until(ExpectedConditions.elementToBeClickable(ShowFilters));
					try {
						a.moveToElement(ShowFilters).click().build().perform();
					}catch(Exception hide) {
						js.executeScript("arguments[0].click();", ShowFilters);
					}
					sleep(3000);
					WebElement TechnicalDetails = driver
							.findElement(By.xpath("//span[text()='Filter Technical Details']"));
					String text2 = ShowFilters.getText();
					wait.until(ExpectedConditions.textToBePresentInElement(ShowFilters, "Show Filters"));
					getScreenshots(driver, browserName, className, testMethodName, "SelectShowFiltersHide", test);
					CSVWriter.ExtentReporting(browserName, className, testMethodName, "SelectShowFiltersHide", test,
							TestScript, TestScript, "Validate if show filters is Hidden",
							"Show filters should be  hidden ",
							" Show filters is hidden under and filter options are not displayed", "Pass", "Yes");

				}
			}

		} catch (Exception e) {
			// TODO: handle exception

			e.printStackTrace();
			getScreenshots(driver, browserName, className, testMethodName, "ShowFilterValidationFail", test);
			CSVWriter.ExtentReporting(browserName, className, testMethodName, "ShowFilterValidationFail", test,
					TestScript, TestScript, "Validate if " + filter + " is Selected", filter + " should be  selected  ",
					filter + " is not Selected", "Fail", "Yes");

		}
		
		
		
	}
*/
	
}
