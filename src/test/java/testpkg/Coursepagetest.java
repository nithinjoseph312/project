package testpkg;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Entribase;
import utilitypkg.Excelutils;

public class Coursepagetest extends Entribase {
	
	@Test(priority=0)
	public void loginVerification()
	{
		String actualurl=driver.getCurrentUrl();
		Assert.assertEquals(actualurl, "https://webapp.entri.app/home", "not same");
	}
	
	@Test(priority=1)
	public void logodisp() throws Exception
	{
		Thread.sleep(3000);
		boolean logo=c.logo();
		assertTrue(logo, "not dispalyed");
	}
	@Test(priority=2)
	public void button()
	{
		c.button();
System.out.println("button clicked");
	}
	@Test(priority=3)
	public void learner()
	{
		c.learner();
		
	}
	@Test(priority=4)
	public void list()

	{
		int li=c.list();
		System.out.println("list size="+li);
		
	}
	@Test(priority=5)
	public void listDisp()
	{
		c.listdisp();
	}
	@Test(priority=6)
	public void profileClick()
	{
		c.profile();
	}
	@Test(priority=7,enabled=false)
	public void profileComplete()
	{
		String x1="C:\\Users\\admin\\Desktop\\Book1.xlsx";
		String sheet="Sheet1";
		int rowcount=Excelutils.getRowCount(x1, sheet);
		for(int i=1;i<=rowcount;i++)
		{
	String username=Excelutils.getCellValue(x1, sheet,i, 0);
	
	System.out.println("username....."+username);
	String email=Excelutils.getCellValue(x1, sheet,i, 0);
	System.out.println("email...."+email);
	
	String loc=Excelutils.getCellValue(x1, sheet,i, 0);
	System.out.println("location...."+loc);
	c.setProfile(username, email, loc);
	
	

			
		}
	}
	
	

}
