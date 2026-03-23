package demo_selenium;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

public class DragAnDrop {

	public static void main(String[] args) {
		WebDriver dr= new ChromeDriver();
		dr.get("https://artoftesting.com/samplesiteforselenium#content");
		WebElement drop=dr.findElement(By.id("myImage"));
		WebElement drop1=dr.findElement(By.id("targetDiv"));
		Actions act= new Actions(dr);
		act.dragAndDrop(drop, drop1).build().perform();

	}

}
