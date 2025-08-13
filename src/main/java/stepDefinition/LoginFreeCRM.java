package stepDefinition;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class LoginFreeCRM {
	WebDriver driver;

    @Given("user is already in login page.")
    public void user_is_already_in_login_page() {
        System.setProperty("webdriver.chrome.driver", "./lib/chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://freecrm.com/");
    }

    @When("user enters username and password.")
    public void user_enters_username_and_password() {
        driver.findElement(By.name("email")).sendKeys("wizsantosh88@gmail.com");
        driver.findElement(By.name("password")).sendKeys("Bagalkot@123");
    }

    @When("click on login button.")
    public void click_on_login_button() {
        driver.findElement(By.xpath("//div[text()='Login']")).click();
    }
}
	
}

	@When("^click on  login button\\.$")
	public void click_on_login_button() {
		
	}
	
}