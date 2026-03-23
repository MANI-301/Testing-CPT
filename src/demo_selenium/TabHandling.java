package demo_selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class TabHandling {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver wb=new ChromeDriver();
		String pw=wb.getWindowHandle();
		wb.get("https://www.google.com");
		wb.switchTo().newWindow(WindowType.TAB);
		String cw=wb.getWindowHandle();
		wb.get("https://www.facebook.com");
		Thread.sleep(4000);
		wb.switchTo().window(pw);
		

	}

}
