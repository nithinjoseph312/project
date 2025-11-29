package testpkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Entribase;

public class Homepagetest extends Entribase {
	@Test(priority=-1)
	public void linkDisplay()
	{
		h.linkDisplay();
	}
	@Test(priority=0)
	public void linkVerification()
	{
		h.linkVerification();
	}
	@Test(priority=1)
	public void logodisp()//display logo
	{
		Assert.assertTrue(h.logoDisp(), "logo is not dispalayed");
	}
	@Test(priority=2)//courses count
	public void courseCount()
	{
	int count=	h.courseCount();
		System.out.println(count);
		
	}
	@Test(priority=3)
	public void searchContent()
	{
		h.setContent("course");
	}
@Test(priority=4)
public void testimonial()
{
	h.testimony();
}
@Test(priority=5)
public void plan()
{
	h.plan();
}
@Test(priority=6)
public void achievements()
{
	h.achievements();
}
@Test(priority=7)
public void enquireNow() throws Exception
{
	h.setEnquire("antojp", "9876898898997");
	



}
@Test(priority=8)
public void sellang() throws Exception
{
	h.langselection();
	
}
@Test(priority=9)
public void selcourse()
{
	h.selcourse();
}
@Test(priority=10)
public void register()
{
	h.regbutton();
}
@Test(priority=11)
public void start()
{
	h.startbutton();
}
}