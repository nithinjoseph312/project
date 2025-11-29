package pagepkg;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Loginuserpage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[1]/header/div/div[2]/button")
	WebElement login;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[4]/div/div[2]/div/li[2]/div/div[2]/h6")
	WebElement goal;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[3]/div/div[3]/div/div[1]/div/div")
	List <WebElement> lang;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[3]/div/div[3]/div/div[1]/div/div[1]/div/div/div/div[1]/img")
	WebElement Malayalam;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[3]/div/div[3]/div/button")
	WebElement button;
	@FindBy(name="Phone")
	WebElement phoneno;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[4]/div/div[3]/div/div[2]/button")
	WebElement continuebutton;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[4]/div/div[3]/div/div/li")
	List<WebElement> learn;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[4]/div/div[3]/div/div/li[2]/div/div[2]/h6")
	WebElement coding;
	
	public Loginuserpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void login()
	{
		login.click();
		
		
	}
public int lang()
{
	return lang.size();
}
public void langSel()
{
	
	for(int i=0;i<=lang.size();i++)
	{
		 System.out.println(lang.get(i).getText());
		 lang.get(i).click();
	}
	
	
	
}
public void user()
{
	login.click();
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(Malayalam));
Malayalam.click();
button.click();

wait.until(ExpectedConditions.visibilityOf(phoneno));
phoneno.sendKeys("9495602010");
continuebutton.click();
wait.until(ExpectedConditions.visibilityOf(goal));
goal.click();

}
public void learn()
{
	System.out.println(learn.size());
	for(int i=0;i<=learn.size();i++)
	{
		 System.out.println(learn.get(i).getText());
		 learn.get(i).click();
	}
	
}
public void codingclick()
{
	WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
	wait.until(ExpectedConditions.visibilityOf(coding));
	
	coding.click();
}

	

}
