package com.mywizardaiops.utilitymthds;

import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.testng.ITestContext;

import com.aventstack.extentreports.ExtentTest;

public class CSVFileWriter extends General_methods{


	public CSVFormatReporter reporter;
	int StepNo=0;
	String ExecutionTime;
	Date cur_dt = null;
	String URL;
	String ReleaseMonth;
	String Region;
	String DeploymentType;
	String ApplicationName;
	String ApplicationVersion;
	//Delimiter used in CSV file
	final String COMMA_DELIMITER = ",";
	final String NEW_LINE_SEPARATOR = "\n";
	ITestContext context;
	//Create a new list of student objects
	public List<CSVFormatReporter> CSVList = new ArrayList<CSVFormatReporter>();

	//CSV file header
	final String FILE_HEADER = "Release Month,Application Name,Application Version,Region,Deployment Type,URL,Type of Testing,Step No,Test Script, Test Script Description,Test Step,Expected Result,Actual Result,Execution Time,Status";

	public void setCommonData(String ReleaseMonth, String ApplicationName, String ApplicationVersion, String Region, String DeploymentType, String URL,ITestContext context){

		this.ReleaseMonth=ReleaseMonth;
		this.ApplicationName=ApplicationName;
		this.ApplicationVersion=ApplicationVersion;
		this.Region=Region;
		this.DeploymentType=DeploymentType;
		this.URL=URL;
		this.context=context;
	}



	public void WriteCsvList(ExtentTest test, String TypeofTesting, String TestScript, String TestScriptDescription, String TestStep, String ExpectedResult, String ActualResult, String Status) {

		//Extent Reporting starts here
		String suiteFileName = context.getCurrentXmlTest().getName();
		String browserNameOS ="";
		if(suiteFileName.contains("Firefox")) {
			browserNameOS= "Firefox";
		}
		else if(suiteFileName.contains("Windows")) {
			browserNameOS= "Windows";
		}
		else if(suiteFileName.contains("IE")) {
			browserNameOS= "IE";
		}
		else {
			browserNameOS= "Chrome";
		}

		if(Status.equalsIgnoreCase("Pass"))
			ExtentTestReporter.pass(test, ActualResult,TypeofTesting,browserNameOS);
		else if (Status.equalsIgnoreCase("Fail"))
			ExtentTestReporter.fail(test, ActualResult,TypeofTesting,browserNameOS);
		else if (Status.equalsIgnoreCase("Skip"))
			ExtentTestReporter.skip(test, ActualResult);
		else if (Status.equalsIgnoreCase("Warn"))
			ExtentTestReporter.warn(test, ActualResult);
		else if (Status.equalsIgnoreCase("info"))
			ExtentTestReporter.info(test, ActualResult);
		//Extent Reporting ends here

		//CSV Reporting Code starts here
		StepNo++;
		cur_dt = new Date();
		SimpleDateFormat simpledateformat = new SimpleDateFormat("MM-dd-yyyy 'at' HH:mm:ss z");
		ExecutionTime = simpledateformat.format(cur_dt);

		if(suiteFileName.contains("Firefox")||suiteFileName.contains("Windows")||suiteFileName.contains("IE")) {
			TypeofTesting = suiteFileName;
		}

		reporter = new CSVFormatReporter(ReleaseMonth, ApplicationName, ApplicationVersion, Region, DeploymentType, URL,TypeofTesting, StepNo,TestScript, TestScriptDescription, TestStep, ExpectedResult, ActualResult, ExecutionTime, Status);


		CSVList.add(reporter);
	}

	public void ExtentReporting(String browserName,String className,String testMethodName, String PanelText,ExtentTest test, String TestScript, String TestScriptDescription, String TestStep, String ExpectedResult, String ActualResult, String Status,String SSStatus) {
		//Extent Reporting starts here
		String TypeofTesting = "Regression";
		String suiteFileName = context.getCurrentXmlTest().getName();
		String browserNameOS ="";

		StepNo++;
		cur_dt = new Date();
		SimpleDateFormat simpledateformat = new SimpleDateFormat("MM-dd-yyyy 'at' HH:mm:ss z");
		ExecutionTime = simpledateformat.format(cur_dt);
		if(suiteFileName.contains("Firefox")||suiteFileName.contains("Windows")||suiteFileName.contains("IE")) {
			TypeofTesting = suiteFileName;
		}
		reporter = new CSVFormatReporter(ReleaseMonth, ApplicationName, ApplicationVersion, Region, DeploymentType, URL, TypeofTesting, StepNo,TestScript, TestScriptDescription, TestStep, ExpectedResult, ActualResult, ExecutionTime, Status);
		CSVList.add(reporter);
		if(suiteFileName.contains("Firefox")) {
			browserNameOS= "Firefox";
		}
		else if(suiteFileName.contains("Windows")) {
			browserNameOS= "Windows";
		}
		else if(suiteFileName.contains("IE")) {
			browserNameOS= "IE";
		}
		else {
			browserNameOS= "Chrome";
		}
		ExtentTestReporter.overAllStatus(test, ActualResult,TypeofTesting,browserNameOS,className,  testMethodName,  PanelText,Status, SSStatus);

		//Extent Reporting ends here


	}


	public void RegressionWriteCsvList(ExtentTest test, String TestScript, String TestScriptDescription, String TestStep, String ExpectedResult, String ActualResult, String Status) {
		//Extent Reporting starts here
		String TypeofTesting = "Regression";

		String suiteFileName = context.getCurrentXmlTest().getName();
		String browserNameOS ="";
		if(suiteFileName.contains("Firefox")) {
			browserNameOS= "Firefox";
		}
		else if(suiteFileName.contains("Windows")) {
			browserNameOS= "Windows";
		}
		else if(suiteFileName.contains("IE")) {
			browserNameOS= "IE";
		}
		else {
			browserNameOS= "Chrome";
		}

		if(Status.equalsIgnoreCase("Pass"))
			ExtentTestReporter.pass(test, ActualResult,TypeofTesting,browserNameOS);
		else if (Status.equalsIgnoreCase("Fail"))
			ExtentTestReporter.fail(test, ActualResult,TypeofTesting,browserNameOS);
		else if (Status.equalsIgnoreCase("Skip"))
			ExtentTestReporter.skip(test, ActualResult);
		else if (Status.equalsIgnoreCase("Warn"))
			ExtentTestReporter.warn(test, ActualResult);
		else if (Status.equalsIgnoreCase("info"))
			ExtentTestReporter.info(test, ActualResult);
		//Extent Reporting ends here

		//CSV Reporting Code starts here
		StepNo++;
		cur_dt = new Date();
		SimpleDateFormat simpledateformat = new SimpleDateFormat("MM-dd-yyyy 'at' HH:mm:ss z");
		ExecutionTime = simpledateformat.format(cur_dt);

		if(suiteFileName.contains("Firefox")||suiteFileName.contains("Windows")||suiteFileName.contains("IE")) {
			TypeofTesting = suiteFileName;
		}
		reporter = new CSVFormatReporter(ReleaseMonth, ApplicationName, ApplicationVersion, Region, DeploymentType, URL,TypeofTesting, StepNo,TestScript, TestScriptDescription, TestStep, ExpectedResult, ActualResult, ExecutionTime, Status);


		CSVList.add(reporter);
	}


	public void regressionWriteCsvList(ExtentTest test, String TestScript, String TestScriptDescription, String TestStep, String ExpectedResult, String ActualResult, String Status) {
		//Extent Reporting starts here
		String TypeofTesting = "Regression";
		String suiteFileName = context.getCurrentXmlTest().getName();
		String browserNameOS ="";
		if(suiteFileName.contains("Firefox")) {
			browserNameOS= "Firefox";
		}
		else if(suiteFileName.contains("Windows")) {
			browserNameOS= "Windows";
		}
		else if(suiteFileName.contains("IE")) {
			browserNameOS= "IE";
		}
		else {
			browserNameOS= "Chrome";
		}


		if(Status.equalsIgnoreCase("Pass"))
			ExtentTestReporter.pass(test, ActualResult,TypeofTesting,browserNameOS);
		else if (Status.equalsIgnoreCase("Fail"))
			ExtentTestReporter.fail(test, ActualResult,TypeofTesting,browserNameOS);
		else if (Status.equalsIgnoreCase("Skip"))
			ExtentTestReporter.skip(test, ActualResult);
		else if (Status.equalsIgnoreCase("Warn"))
			ExtentTestReporter.warn(test, ActualResult);
		else if (Status.equalsIgnoreCase("info"))
			ExtentTestReporter.info(test, ActualResult);
		//Extent Reporting ends here

		//CSV Reporting Code starts here
		StepNo++;
		cur_dt = new Date();
		SimpleDateFormat simpledateformat = new SimpleDateFormat("MM-dd-yyyy 'at' HH:mm:ss z");
		ExecutionTime = simpledateformat.format(cur_dt);
		if(suiteFileName.contains("Firefox")||suiteFileName.contains("Windows")||suiteFileName.contains("IE")) {
			TypeofTesting = suiteFileName;
		}
		reporter = new CSVFormatReporter(ReleaseMonth, ApplicationName, ApplicationVersion, Region, DeploymentType, URL, TypeofTesting, StepNo,TestScript, TestScriptDescription, TestStep, ExpectedResult, ActualResult, ExecutionTime, Status);
		CSVList.add(reporter);
	}

	public void WriteCsvList(String TypeofTesting, String TestScript, String TestScriptDescription, String TestStep, String ExpectedResult, String ActualResult, String Status) {

		String suiteFileName = context.getCurrentXmlTest().getName();

		//CSV Reporting Code starts here
		StepNo++;
		cur_dt = new Date();
		SimpleDateFormat simpledateformat = new SimpleDateFormat("MM-dd-yyyy 'at' HH:mm:ss z");
		ExecutionTime = simpledateformat.format(cur_dt);

		if(suiteFileName.contains("Firefox")||suiteFileName.contains("Windows")||suiteFileName.contains("IE")) {
			TypeofTesting = suiteFileName;
		}

		reporter = new CSVFormatReporter(ReleaseMonth, ApplicationName, ApplicationVersion, Region, DeploymentType, URL,TypeofTesting, StepNo,TestScript, TestScriptDescription, TestStep, ExpectedResult, ActualResult, ExecutionTime, Status);


		CSVList.add(reporter);
	}


	public void RegressionWriteCsvList(String TestScript, String TestScriptDescription, String TestStep, String ExpectedResult, String ActualResult, String Status) {

		String TypeofTesting = "Regression";

		String suiteFileName = context.getCurrentXmlTest().getName();


		//CSV Reporting Code starts here StepNo++; cur_dt = new Date();
		SimpleDateFormat simpledateformat = new SimpleDateFormat("MM-dd-yyyy 'at' HH:mm:ss z"); 
		ExecutionTime =simpledateformat.format(cur_dt);

		if(suiteFileName.contains("Firefox")||suiteFileName.contains("Windows")|| suiteFileName.contains("IE")) { 
			TypeofTesting = suiteFileName;
		} 
		reporter = new CSVFormatReporter(ReleaseMonth, ApplicationName, ApplicationVersion, Region, DeploymentType, URL,TypeofTesting, StepNo,TestScript, TestScriptDescription, TestStep, ExpectedResult, ActualResult, ExecutionTime,  Status);


		CSVList.add(reporter);
	}




	public void regressionWriteCsvList(String TestScript, String TestScriptDescription, String TestStep, String ExpectedResult, String ActualResult, String Status) { String TypeofTesting = "Regression"; String
	suiteFileName = context.getCurrentXmlTest().getName();

	//CSV Reporting Code starts here StepNo++; cur_dt = new Date();
	SimpleDateFormat simpledateformat = new SimpleDateFormat("MM-dd-yyyy 'at' HH:mm:ss z"); 
	ExecutionTime = simpledateformat.format(cur_dt);
	if(suiteFileName.contains("Firefox")||suiteFileName.contains("Windows")|| suiteFileName.contains("IE")) {
		TypeofTesting = suiteFileName;
	} 
	reporter =new CSVFormatReporter(ReleaseMonth, ApplicationName, ApplicationVersion,Region, DeploymentType, URL, TypeofTesting, StepNo,TestScript,TestScriptDescription, TestStep, ExpectedResult, ActualResult, ExecutionTime,Status); 
	CSVList.add(reporter);
	}

	public void writeCsvFile(String fileName) {
		FileWriter fileWriter = null;

		try {
			fileWriter = new FileWriter(fileName);
			//Write the CSV file header
			fileWriter.append(FILE_HEADER.toString());

			//Add a new line separator after the header
			fileWriter.append(NEW_LINE_SEPARATOR);

			//Write a new student object list to the CSV file
			for (CSVFormatReporter tempReporter : CSVList) {
				fileWriter.append(String.valueOf(tempReporter.getReleaseMonth().replaceAll(",", "")));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(String.valueOf(tempReporter.getApplicationName().replaceAll(",", "")));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(String.valueOf(tempReporter.getApplicationVersion().replaceAll(",", "")));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(String.valueOf(tempReporter.getRegion().replaceAll(",", "")));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(String.valueOf(tempReporter.getDeploymentType().replaceAll(",", "")));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(String.valueOf(tempReporter.getURL().replaceAll(",", "")));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(String.valueOf(tempReporter.getTypeofTesting()));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(String.valueOf(tempReporter.getStepNo()));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(tempReporter.getTestScript().replaceAll(",", ""));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(tempReporter.getTestScriptDescription().replaceAll(",", ""));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(tempReporter.getTestStep().replaceAll(",", ""));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(tempReporter.getExpectedResult().replaceAll(",", ""));
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(tempReporter.getActualResult().replaceAll(",", "").toString());
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(tempReporter.getExecutionTime());
				fileWriter.append(COMMA_DELIMITER);
				fileWriter.append(String.valueOf(tempReporter.getStatus()));
				fileWriter.append(NEW_LINE_SEPARATOR);

			}
			// System.out.println(CSVList);
			// System.out.println("CSV file was created successfully !!!");

		} catch (Exception e) {
			// System.out.println("Error in CsvFileWriter !!!");
			//e.printStackTrace();
		} finally {

			try {
				fileWriter.flush();
				fileWriter.close();
			} catch (IOException e) {
				// System.out.println("Error while flushing/closing fileWriter !!!");
				//e.printStackTrace();
			}
			CSVList.clear();
		}
	}
}
