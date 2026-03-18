package Task;



import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Facebook {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver d = new ChromeDriver();
		
		// 1. Open the Face book page or any Web page you want
		d.get("https://www.gmail.com");
		
		
		// 2. Maximize the Web page
		d.manage().window().maximize();
		
		
		// 3. Get window size
		System.out.println(d.manage().window().getSize());
		
		
		// 4. Get the title of the Web page and print it in the console
		String s = d.getTitle();
		System.out.println(s);
		
		
//		5. Minimize the Web page
		d.manage().window().minimize();
		
		
//		6. Apply some waiting time and again maximize the Web page?	
		Thread.sleep(7000);
		d.manage().window().maximize();
		
		
//		7. Get the current URL and print it in the console
		String s1 = d.getCurrentUrl();
		System.out.println(s1);
		
		
//		8. Open Web page in 700 * 800 size
		Dimension d1 = new Dimension(700, 800);
		d.manage().window().setSize(d1);
		
		
//		9. Apply some waiting time and close the browser
		Thread.sleep(5000);
		d.close();
		
	}

}
