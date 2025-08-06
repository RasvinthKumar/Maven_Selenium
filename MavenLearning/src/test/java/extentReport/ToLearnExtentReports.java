package extentReport;

import java.time.LocalDateTime;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ToLearnExtentReports {
	@Test
	public void createreport() {
		
		String timestamp = LocalDateTime.now().toString().replace(":", "-");
		
		//STEP 1: create ExtentSparkReporter object
		ExtentSparkReporter spark=new ExtentSparkReporter("./HTML_reports/ExtentReport_"+timestamp+".html");
		
		//STEP 2: create ExtentReports Object
		ExtentReports ereport=new ExtentReports();
		
		//STEP 3: attach ExtentSparkReporter to ExtentReports
		ereport.attachReporter(spark);
		
		//STEP 4: create ExtentTest object
		ExtentTest test = ereport.createTest("createreport");
		
		//STEP 5: call log(status,"message")
		test.log(Status.PASS, "message added into report");
		
		//STEP 6: call flush()
		ereport.flush();
	}

}
