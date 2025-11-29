package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Coursepage {
	WebDriver driver;
	@FindBy(xpath="/html/body/div[1]/div/div/main/div/header/div/div/div[2]/img")
	WebElement logo;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/main/div/header/div/div/div[1]")
	WebElement hamburgerbutton;
	@FindBy(xpath="/html/body/div[1]/div/div/main/div/header/div/button/p")
	WebElement learner;
	@FindBy(xpath="//*[@id=\"menu-list-grow\"]/div[2]/li")
	List<WebElement> list;
	@FindBy(xpath="//*[contains(@role,'user profile')]/div[2]/div/div[2]/button")
	WebElement profile;
	@FindBy(name="name")
	WebElement name;
	@FindBy(name="email")
	WebElement mail;
	@FindBy(name="locationName")
	WebElement location;
	

	public Coursepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public boolean logo()
	{
		return logo.isDisplayed();
	}
	public void  button()
	{
		 hamburgerbutton.click();
	}
	public void learner()
	{
		learner.click();
	}
	public int list()
	{
		return list.size();
	}
	public void listdisp()
	{
		
		for(int i=0;i<list.size();i++)
		{
			
			System.out.println(list.get(i).getText());
			if(list.get(i).getText().contains("Logout"))
			{
				list.get(i).click();
			}
		
		
		}
		
	}
	public void profile()
	{

		profile.click();
		
	}
	public void setProfile(String username,String email,String loc)
	{
		name.clear();
		name.sendKeys(username);
		mail.clear();
		mail.sendKeys(email);
		location.clear();
		location.sendKeys(loc);
		
		
	}
	
	

	

}
