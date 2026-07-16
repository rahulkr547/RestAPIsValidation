package api.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentManager {

	private static ExtentReports extent;

	public static ExtentReports getInstance() {

		if (extent == null) {
			
			String reportPath = System.getProperty("user.dir") + "/reports/ExtentReport.html";
			System.out.println("Report Path: " + reportPath);
			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);

			spark.config().setDocumentTitle("API Automation Report");
			spark.config().setReportName("Rest Assured Automation Results");

			extent = new ExtentReports();
			extent.attachReporter(spark);

			extent.setSystemInfo("Project", "Rest API Automation");
			extent.setSystemInfo("Framework", "Rest Assured + TestNG");
			extent.setSystemInfo("Tester", "Rahul");
			extent.setSystemInfo("Java Version", System.getProperty("java.version"));
			extent.setSystemInfo("OS", System.getProperty("os.name"));
		}
		return extent;
	}
	
}