package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

public class Loginpage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[1]/header/div/div[2]/button")
	WebElement login;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[3]/div/div[3]/div/div[1]/div/div[1]/div/div/div/div[1]/img")
	WebElement Malayalam;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[3]/div/div[3]/div/div[2]/label/span[1]/input")
	WebElement checkbox;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[3]/div/div[3]/div/button")
	WebElement button;
	@FindBy(name="Phone")
	WebElement phoneno;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[4]/div/div[3]/div/div[2]/button")
	WebElement continuebutton;
	@FindBy(xpath="//*[@id=\"root\"]/div/div/div/div/div[4]/div/div[3]/div/div[1]/div/div[2]/button")
	WebElement otp;
	public Loginpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void login()
	{
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(30));
		wait.until(ExpectedConditions.visibilityOf(login));
		
		login.click();
		Malayalam.click();
Boolean box=checkbox.isSelected();
Assert.assertTrue(box, "not selected");
	}
	public void selContentlang()
	{
		Malayalam.click();
Boolean box=checkbox.isSelected();
Assert.assertTrue(box, "not selected");
button.click();

	}
	public void setPhoneno(String phno)
	{
		phoneno.clear();
		phoneno.sendKeys(phno);
		
	}
	public void continueClick()
	{
		continuebutton.click();
	}
	public void validPhoneno()
	{
		phoneno.clear();
	phoneno.sendKeys("9497083010");
	}
	public void RsndOTP()
	{
		otp.click();
	}
	
	
}
