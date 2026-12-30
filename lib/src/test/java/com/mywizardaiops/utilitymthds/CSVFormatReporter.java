package com.mywizardaiops.utilitymthds;

public class CSVFormatReporter {
	
	private long StepNo=0;
	private String TestScript;
	private String TestScriptDescription;
	private String TestStep;
	private String ExecutionTime;
	private String Status;
	private String TypeofTesting;
	private String URL;
	private String DeploymentType;
	private String ReleaseMonth;
	private String Region;
	private String ApplicationName;
	private String ApplicationVersion;
	private String TestCaseName;
	private String ExpectedResult;
	private String ActualResult;
	
	/**
	 * @param StepNo
	 * @param TestScenario
	 * @param TestScript
	 * @param TestStepDescription
	 * @param Status
	 */
	
	public CSVFormatReporter(String ReleaseMonth,String ApplicationName,String ApplicationVersion, String Region, String DeploymentType, String URL, String TypeofTesting, long StepNo, String TestScript, String TestScriptDescription, String TestStep, String ExpectedResult,
	 String ActualResult, String ExecutionTime, String Status) {
		//super();
		this.StepNo=StepNo;
		this.TestScript = TestScript;
		this.TestScriptDescription = TestScriptDescription;
		this.TestStep = TestStep;
		this.ExpectedResult= ExpectedResult;
		this.ActualResult= ActualResult;
		this.ExecutionTime = ExecutionTime;
		this.Status = Status;
		
		this.ReleaseMonth = ReleaseMonth;
		this.ApplicationName=ApplicationName;
		this.ApplicationVersion=ApplicationVersion;
		this.DeploymentType = DeploymentType;
		this.Region = Region;
		this.URL = URL;
		this.TypeofTesting = TypeofTesting;
	}
	/**
	 * @return the StepNo
	 */
	public long getStepNo() {
		return StepNo;
	}
	/**
	 * @return the TestScript
	 */
	public String getTestScript() {
		return TestScript;
	}
	/**
	 * @return the TestScriptDesc
	 */
	public String getTestScriptDescription() {
		return TestScriptDescription;
	}
	/**
	 * @return the TestStep
	 */
	public String getTestStep() {
		return TestStep;
	}
	/**
	 * @return the ActualResult
	 */
	public String getActualResult() {
		return ActualResult;
	}

	/**
	 * @return the ExpectedResult
	 */
	public String getExpectedResult() {
		return ExpectedResult;
	}
	/**
	 * @return the Execution Time
	 */
	public String getExecutionTime() {
		return ExecutionTime;
	}
	/**
	 * @return the Status
	 */
	public String getStatus() {
		return Status;
	}
	public String getTypeofTesting() {
		return TypeofTesting;
	}
	/**
	 * @return the URL
	 */
	
	
	public String getURL() {
		return URL;
	}
	/**
	 * @param URL to set
	 */
	public void setURL(String URL) {
		this.URL = URL;
	}
	/**
	 * @return the Region
	 */
	public String getRegion() {
		return Region;
	}
	/**
	 * @return the DeploymentType
	 */
	public String getDeploymentType() {
		return DeploymentType;
	}
	public String getReleaseMonth() {
		return ReleaseMonth;
	}
	/**
	 * @return the ApplicationName
	 */
	public String getApplicationName() {
		return ApplicationName;
	}
	
	
	/**
	 * @return the ApplicationName
	 */
	public String getApplicationVersion() {
		return ApplicationVersion;
	}
	
	
//	@Override
//	public String toString() {
//		return "Report [Release Month=" + ReleaseMonth+"URL=" + URL +", Region=" + Region+", +", Type of Testing=" + TypeofTesting +", StepNo=" + StepNo + ", TestScript=" + TestScript
//				+ ", TestScriptDescription=" + TestScriptDescription + ", TestStep=" + TestStep +
//				", ActualResult=" + ActualResult + ", ExpectedResult=" + ExpectedResult +
//				", ExecutionTime=" + ExecutionTime + ", Status=" + Status + "]";
//	}
}
