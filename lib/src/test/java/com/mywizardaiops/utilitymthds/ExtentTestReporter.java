package com.mywizardaiops.utilitymthds;

import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.observer.entity.MediaEntity.*;

public class ExtentTestReporter {

	ITestContext context;
	String suiteFileName = context.getCurrentXmlTest().getName();

	public static void pass(ExtentTest test, String message, String TypeofTesting, String browserNameOS) {
		test.pass(message).assignCategory(TypeofTesting).assignDevice(browserNameOS);

	}

	// Print Markup
	public static void pass(ExtentTest test, Markup markup, String TypeofTesting, String browserNameOS) {
		test.pass(markup.getMarkup()).assignCategory(TypeofTesting).assignDevice(browserNameOS);
	}

	// Add highlights to passed log messages
	public static void pass_highlightedtext(ExtentTest test, String highlightedmessage, String TypeofTesting,
			String browserNameOS) {
		test.pass(MarkupHelper.createLabel(highlightedmessage, ExtentColor.BLUE).getMarkup())
		.assignCategory(TypeofTesting).assignDevice(browserNameOS);
	}

	// Print log message for failed step
	public static void fail(ExtentTest test, String message, String TypeofTesting, String browserNameOS) {
		test.fail(message).assignCategory(TypeofTesting).assignDevice(browserNameOS);
	}

	// Print Markup
	public static void fail(ExtentTest test, Markup markup, String TypeofTesting, String browserNameOS) {
		test.fail(markup.getMarkup()).assignCategory(TypeofTesting).assignDevice(browserNameOS);
	}

	// Add highlights to passed log messages
	public static void fail_highlightedtext(ExtentTest test, String highlightedmessage, String TypeofTesting,
			String browserNameOS) {
		test.fail(MarkupHelper.createLabel(highlightedmessage, ExtentColor.BLUE).getMarkup())
		.assignCategory(TypeofTesting).assignDevice(browserNameOS);
	}

	// Print log message for info step
	public static void info(ExtentTest test, String message) {
		test.info(message);
	}

	public static void warn(ExtentTest test, String message) {
		test.warning(message);
	}

	public static void skip(ExtentTest test, String message) {
		test.skip(message);
	}

	// Attach screenshots to report

	public static void pass(ExtentTest test, String message, String TypeofTesting, String browserNameOS,
			String className, String testMethodName, String PanelText) {
		String attachIamge = "./Screenshots/" + browserNameOS + "/" + className + "/" + testMethodName + "/" + PanelText
				+ ".png";
		test.pass(MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
	}

	public static void fail(ExtentTest test, String message, String TypeofTesting, String browserNameOS,
			String className, String testMethodName, String PanelText) {
		String attachIamge = "./Screenshots/" + browserNameOS + "/" + className + "/" + testMethodName + "/" + PanelText
				+ ".png";
		test.fail(MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
	}

	public static void skip(ExtentTest test, String message, String TypeofTesting, String browserNameOS,
			String className, String testMethodName, String PanelText) {
		String attachIamge = "./Screenshots/" + browserNameOS + "/" + className + "/" + testMethodName + "/" + PanelText
				+ ".png";
		test.skip(MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
	}

	public static void info(ExtentTest test, String message, String TypeofTesting, String browserNameOS,
			String className, String testMethodName, String PanelText) {
		String attachIamge = "./Screenshots/" + browserNameOS + "/" + className + "/" + testMethodName + "/" + PanelText
				+ ".png";
		test.info(MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
	}

	public static void warn(ExtentTest test, String message, String TypeofTesting, String browserNameOS,
			String className, String testMethodName, String PanelText) {
		String attachIamge = "./Screenshots/" + browserNameOS + "/" + className + "/" + testMethodName + "/" + PanelText
				+ ".png";
		test.warning(MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
	}

	public static void overAllStatus(ExtentTest test, String message, String TypeofTesting, String browserNameOS,
			String className, String testMethodName, String PanelText, String Status, String ScreenshotStatus) {
		String attachIamge = "./Screenshots/" + browserNameOS + "/" + className + "/" + PanelText + ".png";
		test.assignCategory(TypeofTesting).assignDevice(browserNameOS);

		if (Status.equalsIgnoreCase("Pass")) {
			if (ScreenshotStatus.equalsIgnoreCase("Yes")) {
				test.pass(message, MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
			} else if (ScreenshotStatus.equalsIgnoreCase("No")) {
				test.pass(message);
			} else {
				System.out.println("Please check the input for the screenshot status");
			}
		} else if (Status.equalsIgnoreCase("Fail")) {
			if ((ScreenshotStatus.equalsIgnoreCase("Yes")) || (ScreenshotStatus.equalsIgnoreCase("No"))) {

				test.fail(message, MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());

			} else {
				System.out.println("Please check the input for the screenshot status");
			}

		} else if (Status.equalsIgnoreCase("Skip")) {
			if (ScreenshotStatus.equalsIgnoreCase("Yes")) {
				test.skip(message, MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
			} else if (ScreenshotStatus.equalsIgnoreCase("No")) {
				test.skip(message);
			} else {
				System.out.println("Please check the input for the screenshot status");
			}

		} else if (Status.equalsIgnoreCase("Info")) {
			if (ScreenshotStatus.equalsIgnoreCase("Yes")) {
				test.info(message, MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
			} else if (ScreenshotStatus.equalsIgnoreCase("No")) {
				test.info(message);
			} else {
				System.out.println("Please check the input for the screenshot status");
			}
		} else if (Status.equalsIgnoreCase("Warning")) {
			if (ScreenshotStatus.equalsIgnoreCase("Yes") || ScreenshotStatus.equalsIgnoreCase("No")) {
				test.warning(message, MediaEntityBuilder.createScreenCaptureFromPath(attachIamge).build());
			} else {
				System.out.println("Please check the input for the screenshot status");
			}
		}
	}
}
