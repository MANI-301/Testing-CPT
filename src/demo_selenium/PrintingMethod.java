package demo_selenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class PrintingMethod {
	public static void main(String[] args) throws Exception {
		WebDriver d = new EdgeDriver();
		d.get("https://www.gmail.com");
		String s = d.getTitle();
		 String s1 = d.getCurrentUrl();
		 String s2 = d.getPageSource();
		 Dimension s3 = d.manage().window().getSize();
		
		Dimension d1 =  new Dimension(1000, 2000);
		
		d.manage().window().setSize(d1);
		Thread.sleep(6000);
		d.close();
//		System.out.println(s3);
	}

}
