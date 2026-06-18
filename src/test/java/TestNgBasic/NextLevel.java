package TestNgBasic;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class NextLevel {
	
	@Test(invocationCount = 2,threadPoolSize = 2)
	public void SingUp() throws InterruptedException {
		System.out.println("SingUp");
	
	WebDriver driver = new ChromeDriver(); 
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
	WebDriverWait Wait = new WebDriverWait(driver, Duration.ofSeconds(1000));
	driver.get("https://staging.aabsweets.com:4201/");
	//		driver.get("https://staging.aabsweets.com:4210/");


	WebElement ClickDown = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[.=' Login ']")));
	ClickDown.click();

	try {

		WebElement Chose = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='swal2-confirm swal2-styled']")));
		WebElement okBtn = driver.findElement(By.xpath("//button[contains(translate(text(),'OK','ok'),'ok')]") );
		Thread.sleep(500);
		okBtn.click();

	} catch (Exception deniedLocation) {
		System.out.println("You have denied location access. Some features may not work properly.");
	}

	WebElement LoginBtn = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("terminal")));
	LoginBtn.click();

	Select terminalSelect = new Select(LoginBtn);
	terminalSelect.selectByVisibleText("STORE TERMINAL");

	WebElement UserName = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user_name")));
	UserName.sendKeys("Rajarajan.e@erp");

	WebElement Password = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password")));
	Password.sendKeys("Raja@0510#");

	WebElement SubmitBtn = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@value='Submit']")));
	SubmitBtn.click();

	Thread.sleep(2000);

	Actions actions = new Actions(driver);
	actions
	.keyDown(Keys.CONTROL)
	.sendKeys("K")
	.keyUp(Keys.CONTROL)
	.perform(); 
	Thread.sleep(2000);

	WebElement searchInput = driver.findElement(By.id("menuSearch"));
	Thread.sleep(1000);

	searchInput.sendKeys("GRN - Inventory");
	Thread.sleep(1000);

	searchInput.sendKeys(Keys.ENTER);

	Thread.sleep(3000); 
	System.out.println("Bill Verification screen opened");

	Thread.sleep(1000);
	WebElement factoryIconBtn = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-icon[.='factory']")));
	factoryIconBtn.click();

	Thread.sleep(1000);
	WebElement ViewBtn1 = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[.=' View ']")));
	ViewBtn1.click();

	Thread.sleep(1000);
	WebElement FromDate = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("fromDate")));
	Thread.sleep(500);
	FromDate.clear();
	Thread.sleep(500);
	FromDate.sendKeys(Keys.chord(Keys.CONTROL, "a", Keys.DELETE));
	Thread.sleep(500);
	FromDate.sendKeys("26-Jan-2026");

	Thread.sleep(1000);
	WebElement Status = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("status")));
	Status.click();
	Thread.sleep(1000);
	WebElement FreshClick = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-option//span[normalize-space()='FRESH']")));
	FreshClick.click();

	Thread.sleep(1000);
	WebElement ChoeseShift = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("shift")));
	ChoeseShift.click();

	Thread.sleep(1000);
	WebElement Alloption = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//mat-option//span[normalize-space()='ALL']")));
	Alloption.click();

	Thread.sleep(1000);
	WebElement ViewBtn = Wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[.=' View ']")));
	ViewBtn.click();

	System.out.println("Working view Btn");

	Thread.sleep(500);
	List<WebElement> rows = Wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//table[@id='tableId']/tbody/tr")));

	System.out.println("Total rows: " + rows.size());


	for(int i = 1; i <= rows.size(); i++) {

		WebElement clickIconBtn = Wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//table[@id='tableId']/tbody/tr[" + i + "]//i[contains(@class,'fa-hand-o-right')]")));
		Thread.sleep(1000);
		clickIconBtn.click();

		// save
		WebElement saveBtn = Wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//mat-icon[.='save']")));
		Thread.sleep(1000);
		saveBtn.click();

		// confirm yes
		WebElement confirmBtn = Wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.='Yes']")));
		Thread.sleep(1000);
		confirmBtn.click();
		
		

		// ok
		WebElement okBtn = Wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[.='OK']")));
		Thread.sleep(1000);
		okBtn.click();

		// back to factory list
		WebElement factoryIconBtn2 = Wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//mat-icon[.='factory']")));
		Thread.sleep(1000);
		factoryIconBtn2.click();




	}

	}
	
	
}
