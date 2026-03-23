package demo_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown_list {

	public static void main(String[] args) {
WebDriver wb=new ChromeDriver();
		
		wb.get("https://artoftesting.com/samplesiteforselenium");
		
	    WebElement dropdown=wb.findElement(By.id("testingDropdown"));
	    
	    Select s=new Select(dropdown);
	    
//	    s.selectByVisibleText("Database Testing");
	    s.selectByIndex(1);

	}

}
