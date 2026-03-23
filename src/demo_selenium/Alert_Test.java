package demo_selenium;


import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alert_Test {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver wb=new ChromeDriver();
		wb.get("https://artoftesting.com/samplesiteforselenium");
		
		WebElement alter=wb.findElement(By.xpath("//button[@onclick=\"generateAlertBox()\"]"));
		
		alter.click();
		
		Alert a=wb.switchTo().alert();
		Thread.sleep(4000);
		a.accept();
		
		
//		WebElement link=wb.findElement(By.linkText("This is a link"));
//		link.click();
//		
		WebElement link=wb.findElement(By.partialLinkText("This"));
		link.click();

	}

}

