package testpkg;

import java.time.Duration;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import basepkg.Entribase;

public class Loginuserpagetest extends Entribase {
	@Test(priority=1)
	public void langSelection()
	{
		
		u.login();
		int l=u.lang();
		System.out.println(l);
		u.langSel();
		
	
		
	

	}
	@Test(priority=2)
	public void userlogin()
	{
		
		u.user();
	}
	@Test(priority=3,enabled=false)
	public void learnSel()
	{
		u.learn();
	}
	@Test(priority=4)
	public void codingClick()
	{
		u.codingclick();
	}
}
