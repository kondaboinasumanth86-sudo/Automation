package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		Select title=new Select(driver.findElement(By.id("user_title")));
		//BY index
		title.selectByIndex(8);
		Thread.sleep(2000);
		//by value
		title.selectByValue("Captain");
		Thread.sleep(2000);
		//by visibletest
		title.selectByVisibleText("Miss");
		Thread.sleep(2000);
		//by contain visibletest
		title.selectByContainsVisibleText("Lady");
		//year
		Select year = new Select(driver.findElement(By.id("user_dateofbirth_1i")));
		year.selectByValue("1990");
		//month
		Select month = new Select(driver.findElement(By.id("user_dateofbirth_2i")));
		month.selectByVisibleText("April");
		//date
		Select date = new Select(driver.findElement(By.id("user_dateofbirth_3i")));
		date.selectByValue("10");
		//firstname
		
		
		
		

	}

}
