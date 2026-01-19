package Pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class automationtestpratice {

	public static void main(String[] args) {
   WebDriver driver = new EdgeDriver();
   driver.get("https://testautomationpractice.blogspot.com/");
   driver.manage().window().minimize();
     
   //first name
   driver.findElement(By.id("name")).sendKeys("sumanth");
   //email
   driver.findElement(By.id("email")).sendKeys("sumanth12@gmail.com");	
   //mobile number
   driver.findElement(By.id("phone")).sendKeys("8688097692");
   //address
   driver.findElement(By.id("textarea")).sendKeys("kothagudem(dt),palvoncha");
   //gender
   driver.findElement(By.id("male")).click();
   
   
	}

}
