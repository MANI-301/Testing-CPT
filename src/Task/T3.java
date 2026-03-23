package Task;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebDriver;
	import org.openqa.selenium.WebElement;
	import org.openqa.selenium.chrome.ChromeDriver;
	import org.openqa.selenium.support.ui.Select;


		public class T3 {

		public static void main(String[] args) {
			
			WebDriver wb = new ChromeDriver();
			
			wb.get("https://demo.automationtesting.in/Register.html");
			
			
			WebElement year=wb.findElement(By.id("yearbox"));
			
			Select y=new Select(year);
			y.selectByIndex(87);
			
			
			WebElement month=wb.findElement(By.xpath("//select[@ng-model='monthbox']"));
			Select m=new Select(month);
			m.selectByVisibleText("May");
			
			WebElement day =wb.findElement(By.id("daybox"));
			Select d= new Select(day);
			d.selectByIndex(18);
			
		
			

		}

	}


