package demo_selenium;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class NavigateMethods {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver wb =new ChromeDriver();
		wb.navigate().back();	
		wb.get("https://www.flipkart.com/");
		wb.get("https://www.google.com");
		
//		WebDriver wb1= new EdgeDriver();
//		
//		wb1.get("https://webmail.changepond.com/webmail/");
		
		Thread.sleep(5000);
		wb.navigate().back();	
		Thread.sleep(5000);
		wb.navigate().forward();
		Thread.sleep(2000);
		wb.navigate().refresh();
		}

}
