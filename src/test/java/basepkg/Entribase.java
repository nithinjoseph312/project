package basepkg;

import java.lang.reflect.Method;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import pagepkg.Coursepage;
import pagepkg.Homepage;
import pagepkg.Loginpage;
import pagepkg.Loginuserpage;

public class Entribase {
	
	public static ExtentSparkReporter reporter;
	public static ExtentTest test;
	public static ExtentReports extent;
	public static WebDriver driver;
	public Homepage h;
	public Loginpage l;
	public Loginuserpage u;
	public Coursepage c;
	@BeforeTest
	public void setUp()
	{
		reporter=new ExtentSparkReporter("./report/myreport2.html");
		reporter.config().setDocumentTitle("automation report");
		reporter.config().setReportName("functional test");
		reporter.config().setTheme(Theme.DARK);
		extent=new ExtentReports();
		extent.attachReporter(reporter);
		extent.setSystemInfo("hostname", "localhost");
		extent.setSystemInfo("Webapp", "entri");
		extent.setSystemInfo("OS", "windows10");
		extent.setSystemInfo("Testername","Nithin Joseph");
		extent.setSystemInfo("Browsername", "chrome");
	
		driver=new ChromeDriver();
		driver.get("https://entri.app/#page-top");
		driver.manage().window().maximize();
	}
	@BeforeMethod
	public void mthd(Method method)
	{
		h=new Homepage(driver);
		l=new Loginpage(driver);
		u=new Loginuserpage(driver);
		c=new Coursepage(driver);
		test=extent.createTest(method.getName());
	}
	@AfterMethod
	public void aftmthd(ITestResult result) 
	{
		if(result.getStatus()==ITestResult.FAILURE)
		{
			test.log(Status.FAIL,"testcase is failed is"+result.getName());
			test.log(Status.FAIL, "testcase is failed is"+result.getThrowable());
			
		}
		else if(result.getStatus()==ITestResult.SKIP)
		{
			test.log(Status.SKIP, "testcase is skipped"+result.getName());
		}
		else if(result.getStatus()==ITestResult.SUCCESS)
		{
			test.log(Status.PASS, "testcase passed "+result.getName());
		}
			
	}
	@AfterTest
	public void tearDown()
	{
		extent.flush();
	}


	

	

}
