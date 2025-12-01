package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HouseLoginPage {
	
	 WebDriver driver;

	@FindBy(xpath="//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	WebElement log;
	

	@FindBy(id="CustomerEmail")
	WebElement mail;
	
	@FindBy(id="CustomerPassword")
	WebElement pswd;
	
	@FindBy(xpath="/html/body/div[2]/main/section/div/div/div/div/div[1]/div[2]/form/div/div[3]")
	
	
	WebElement signup;


	public HouseLoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this); 
    }

    public void clickLogin() {
        log.click();
    }

    public void passValues(String email, String pwd) {
        mail.sendKeys(email);
        pswd.sendKeys(pwd);
        
    }
    public void signUp() {
        signup.click();
    }

	public String title() {
		// TODO Auto-generated method stub
		return driver.getTitle();
	}

}