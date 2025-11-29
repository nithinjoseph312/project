package testpkg;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Entribase;
import utilitypkg.Excelutils;


public class Loginpagetest extends Entribase {
	@Test(priority=1)
	public void login()
	{
		l.login();
	}
	@Test(priority=2)
	public void langContent()
	{
		l.selContentlang();
		
	}
	@Test(priority=3)
	public void phonenoWihData() throws Exception 
	{
		String x1="C:\\Users\\admin\\Desktop\\Book1.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelutils.getRowCount(x1, sheet);
		for(int i=1;i<=rowcount;i++)
		{
	String phno=Excelutils.getCellValue(x1, sheet,i, 2);
	System.out.println("phoneno....."+phno);
	l.setPhoneno(phno);

			
		}
		Thread.sleep(3000);
		
					
	}
	@Test(priority=4)
public void vaildPhoneno() throws Exception
{
	

	l.continueClick();
	Thread.sleep(33000);
	
	l.RsndOTP();
File src=	((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
FileHandler.copy(src, new File("./screenshots/otpshot.png"));
driver.navigate().to("https://webapp.entri.app/user/login/");


}
	
	

}



