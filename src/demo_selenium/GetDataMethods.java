package demo_selenium;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class GetDataMethods {

	public static void main(String[] args) {
		
		WebDriver wb= new EdgeDriver();
		
		wb.get("https://www.selenium.dev/downloads/");
		
		System.out.println(wb.getTitle());
		
		String title =wb.getTitle(); // fetch title of web page 
		String url=wb.getCurrentUrl(); // fetch URL of page 
		String pageSource=wb.getPageSource();// source code of page
		Dimension  size=wb.manage().window().getSize(); //fetch size of page 
		
		Dimension d=new Dimension(500, 600);
		wb.manage().window().setSize(d); //setting size of page 
		Dimension  size1=wb.manage().window().getSize();
		
		
		System.out.println(title);
		System.out.println(url); 
//		System.out.println(pageSource); 
		System.out.println(size);
		System.out.println(size1);
		
		
		try {
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		
		wb.close();

	}

}
