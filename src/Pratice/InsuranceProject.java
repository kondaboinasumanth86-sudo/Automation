package Pratice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class InsuranceProject {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		
		Select title = new Select(driver.findElement(By.id("user_title")));
		title.selectByValue("Mr");
		//firstname
		driver.findElement(By.id("user_firstname")).sendKeys("sumanth");
		//surname
		driver.findElement(By.id("user_surname")).sendKeys("kondaboina");
		//phone number
		driver.findElement(By.id("user_phone")).sendKeys("1234567890");
		//year
	    Select year = new Select(driver.findElement(By.name("year")));
	    year.selectByValue("1937");
	    //month
	    Select month = new Select(driver.findElement(By.name("month")));
	    month.selectByValue("8");
	    //date
	    Select date = new Select(driver.findElement(By.name("date")));
	    date.selectByValue("7");
	    //Radio button
	       driver.findElement(By.name("licencetype")).click();
	    //// License Period
	       Select License_Period = new Select(driver.findElement(By.name("licenceperiod")));
	       License_Period.selectByValue("10");
	    // Occupation'
	       Select Occupation= new Select(driver.findElement(By.name("occupation")));
	       Occupation.selectByValue("10");
	    //for address street
	       driver.findElement(By.name("street")).sendKeys("road no:1");
	       //city
	       driver.findElement(By.name("city")).sendKeys("kothagudem");
	       //country
	       driver.findElement(By.id("user_address_attributes_county")).sendKeys("india");
	       //For Post Code
	       driver.findElement(By.id("user_address_attributes_postcode")).sendKeys("12345");
	       //email
	       driver.findElement(By.id("user_user_detail_attributes_email")).sendKeys("sumanth12@gmail.com");
	       //For Password
	       driver.findElement(By.id("user_user_detail_attributes_password")).sendKeys("sumanth@098");
	       // conform password
	       driver.findElement(By.id("user_user_detail_attributes_password_confirmation")).sendKeys("sumanth@098");
	       //create botton
	       driver.findElement(By.name("submit")).click();
	       //For Email
	       driver.findElement(By.name("email")).sendKeys("sumanth@12gmail.com");
	       //For Password
	       driver.findElement(By.id("password")).sendKeys("sumanth@098");
	       //For Login
	       driver.findElement(By.name("submit")).click();
	      
	       




	       
	       
	       
	       


	       
	       


	       
		
		
		

	}

}
