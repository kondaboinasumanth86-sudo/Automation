package Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class FileUpload {

	public static void main(String[] args) {
		WebDriver driver = new EdgeDriver();
		driver.get("http://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		WebElement SingleFileInput = driver.findElement(By.id("singleFileInput"));
		String filepath = "C:\\Users\\user\\Pictures\\Screenshots\\Screenshot 2025-11-18 204727.png";
		SingleFileInput.sendKeys(filepath);
		
		WebElement MultipleFileInput = driver.findElement(By.id("multipleFilesInput"));
		String filepath1 = "C:\\Users\\user\\Pictures\\Screenshots\\Screenshot 2025-11-18 204727.png";
		String filepath2 ="C:\\Users\\user\\Pictures\\Screenshots\\Screenshot 2025-11-18 204542.png";
		MultipleFileInput.sendKeys(filepath1);
		MultipleFileInput.sendKeys(filepath2);
		
	}

}
