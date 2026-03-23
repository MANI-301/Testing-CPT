package demo_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class PracticeTestAutomation2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriver wb = new ChromeDriver();
		wb.get("https://demo.automationtesting.in/Register.html");

		wb.manage().window().maximize();
		
		
		WebElement firstName = wb.findElement(By.cssSelector("input[placeholder='First Name']"));
		firstName.sendKeys("Tirumala");
		
		WebElement lastName = wb.findElement(By.cssSelector("input[placeholder='Last Name']"));
		lastName.sendKeys("rao");
		
		WebElement address=wb.findElement(By.cssSelector("textarea[rows='3']"));
		lastName.sendKeys("1-190, CHENNAI");
		
		WebElement maleRadio = wb.findElement(By.cssSelector("input[value='Male']"));
		maleRadio.click();
		
		Thread.sleep(3000);
		
		WebElement femaleRadio = wb.findElement(By.cssSelector("input[value='FeMale']"));
		femaleRadio.click();
		
		
		WebElement checkbox1=wb.findElement(By.id("checkbox1"));
		checkbox1.click();
		
		WebElement checkbox2=wb.findElement(By.id("checkbox2"));
		checkbox2.click();
		
		WebElement checkbox3=wb.findElement(By.id("checkbox3"));
		checkbox3.click();
		
		
		
		
		
	}

}
