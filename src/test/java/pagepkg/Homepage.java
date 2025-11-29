package pagepkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Homepage {
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"page-top\"]/nav/div/div[1]/a/img")
	WebElement logo;
	@FindBy(xpath="//*[@id='page-top']/nav/div/div[1]/div/div/div[2]/div/div")
	List<WebElement> courses;
	@FindBy(xpath="//*[@id=\"search_course_field\"]")
	WebElement search;
	@FindBy(xpath="//*[@id=\"entriNavbar\"]/ul/li[1]/a")
	WebElement testimonial;
	@FindBy(xpath="//*[@id=\"entriNavbar\"]/ul/li[2]/a")
	WebElement plan;
	@FindBy(xpath="//*[@id=\"entriNavbar\"]/ul/li[3]/a")
	WebElement achievements;
	@FindBy(xpath="//*[@id=\"navbar-enquire-now-btn\"]")
	WebElement enquirenow;
	@FindBy(xpath="//*[@id=\"user_name\"]")
	WebElement fullname;
	@FindBy(xpath="//*[@id=\"phone_number_input\"]")
	WebElement phoneno;
	@FindBy(xpath="//*[@id=\"collect-lead-data-footer\"]/div/div[4]/div/div[1]")
	WebElement language;
	@FindBy(xpath="//*[@id=\"collect-lead-data-footer\"]/div/div[5]/div/div[1]")
	WebElement course;
	@FindBy(xpath="//*[@id=\"leadCollectionFooterSubmitBtn\"]")
	WebElement register;
	@FindBy(xpath="//*[@id=\"navbar-start-learning-btn\"]")
	WebElement start;
	@FindBy(xpath="//*[@class=\"simple-select-option\"]")
	List<WebElement> languagelist;
	@FindBy(tagName="a")
	List<WebElement> links;

	

	public Homepage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public boolean logoDisp()
	{
		return logo.isDisplayed();
	}
	public int courseCount()
	{
		return courses.size();
		
		
	}

	public void setContent(String content)
	{
		search.sendKeys(content);
	}
	public void testimony()
	{
		testimonial.click();
	}
	public void plan()
	{
		plan.click();
	}
	public void achievements()
	{
		achievements.click();
	}
	public void enquirenow()
	{
		enquirenow.click();
	}
	public void setEnquire(String name,String num)
	{
		fullname.sendKeys(name);
		phoneno.sendKeys(num);
		
	}
public void langselection() throws Exception
{
	 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
	    wait.until(ExpectedConditions.elementToBeClickable(language));
	
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", language);
		for(int i=0;i<languagelist.size();i++)
		{
			System.out.println(languagelist.get(i).getText());
			if(languagelist.get(i).getText().equalsIgnoreCase("telugu"))
			{
				languagelist.get(i).click();
				break;
			}
			
		}
		driver.findElement(By.xpath("//*[@id=\"collect-lead-data-footer\"]/div/div[4]/div/div[2]/div[3")).click();
	 

	
}
	public void selcourse()
	{

		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
		    wait.until(ExpectedConditions.elementToBeClickable(course));
		
		    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", course);
		    driver.findElement(By.xpath("//*[@id=\"collect-lead-data-footer\"]/div/div[5]/div/div[2]/div[3]")).click();
		   
		
	}
	public void regbutton()
	{
		register.click();
	}
	public void startbutton()
	{
		start.click();
	}
	public void linkDisplay()
	{

	System.out.println("total link="+links.size());
	for(WebElement ele:links)
	{
		String link=ele.getAttribute("href");
	    String linkText=ele.getText();
		System.out.println("link="+link+"-------"+linkText);
	}
	}
	public void linkVerification()
	{
	List<WebElement> link=driver.findElements(By.tagName("a"));
	for(WebElement ele:link)
	{
		String links=ele.getAttribute("href");
		linkVerify(links);
	}
	
	}
	private void linkVerify(String links) {
		try {
			URI ob=new URI(links);
			HttpURLConnection con=(HttpURLConnection)ob.toURL().openConnection();
			con.connect();
			if(con.getResponseCode()==200)
			{
				System.out.println("successful link......."+links);
				
			}
			else if(con.getResponseCode()==404)
			{
				System.out.println("broken link......."+links);
			}
			else
			{
				System.out.println("other link...."+links);
			}
		} catch (Exception e) {
			
		System.out.println(e.getMessage());
		}
	
		
	}

}
