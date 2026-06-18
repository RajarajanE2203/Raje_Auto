package Annotations;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class Testing_NG {
	
	@Parameters({"your_name","your_pass"})
	@Test()
	public void Login(String User, String Pass) {
		
		WebDriver driver  = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.get("https://staging.aabsweets.com:4200/");
		try {

			WebElement Chose = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='swal2-confirm swal2-styled']")));
			WebElement okBtn = driver.findElement(By.xpath("//button[contains(translate(text(),'OK','ok'),'ok')]") );
			Thread.sleep(500);
			okBtn.click();

		} catch (Exception deniedLocation) {
			System.out.println("You have denied location access. Some features may not work properly.");
		}
		
		WebElement loginBtn = Wait.until(ExpectedConditions.elementToBeClickable(By.id("BtnLogin1")));
		loginBtn.click();
		
		WebElement UserName = Wait.until(ExpectedConditions.elementToBeClickable(By.id("your_name")));
		UserName.sendKeys(User);
		
		WebElement Password = Wait.until(ExpectedConditions.elementToBeClickable(By.id("your_pass")));
		Password.sendKeys(Pass,Keys.ENTER);
	}
}
