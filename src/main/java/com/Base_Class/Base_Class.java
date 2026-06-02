package com.Base_Class;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Base_Class {

	public static WebDriver driver;
	public static WebDriverWait wait;

	public static WebDriver Browser_lauch() {
		 driver = new ChromeDriver();
		 wait=new WebDriverWait(driver,Duration.ofSeconds(60));
		driver.get("https://d1b2j2qkt1bss3.cloudfront.net/");
		return driver;
	  }

        //maximize

	     public static void maximize() {
	   	    driver.manage().window().maximize();

	    }

	    // quit browser
	
		public static void closeBrowser() {
			driver.quit();
		}

		// Click
		
		public void click(WebElement element) {

			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
		}
		
		
		// Sendkeys
		
		public void sendKeys(WebElement element, String value) {
			wait.until(ExpectedConditions.visibilityOf(element));
			element.clear();
			element.sendKeys(value);
		}

		// clear
		
		public void clear(WebElement element) {
			wait.until(ExpectedConditions.visibilityOf(element));
			element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
			element.sendKeys(Keys.DELETE);
		}

         
	   // get text
		
		public String getText(WebElement element) {
			return wait.until(ExpectedConditions.visibilityOf(element)).getText();
		}

		// wait
		public void waitForVisibility(WebElement element) {
			 wait.until(ExpectedConditions.visibilityOf(element));
		}
		
		// robot class
		public static void uploadRobot1(WebElement ro,String Filepath) throws AWTException {
			ro.click();
			
			
			StringSelection selection = new StringSelection(Filepath);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection,null);
			
			Robot ro1 = new Robot();
			ro1.delay(2000);
			ro1.keyPress(KeyEvent.VK_CONTROL);
			ro1.keyPress(KeyEvent.VK_V);
			ro1.keyRelease(KeyEvent.VK_V);
			ro1.keyRelease(KeyEvent.VK_CONTROL);

			ro1.keyPress(KeyEvent.VK_ENTER);
			ro1.keyRelease(KeyEvent.VK_ENTER);
		}
		
		// Scroll
		public void scrollAndClickEle(WebElement element) {
			wait.until(ExpectedConditions.visibilityOf(element));
			new Actions(driver).moveToElement(element).click().perform();
		}

		// Drop down
		
		public void selectDropdownByVisibleText(WebElement dropdown, String value) {
			wait.until(ExpectedConditions.visibilityOf(dropdown));
			wait.until(ExpectedConditions.elementToBeClickable(dropdown));
			new Select(dropdown).selectByVisibleText(value);
		}

		public void selectDropdownByValue(WebElement dropdown, String value) {
			Select select = new Select(dropdown);
			select.selectByValue(value);
		}

		public void selectDropdownByIndex(WebElement dropdown, int index) {
			Select select = new Select(dropdown);
			select.selectByIndex(index);
		}
     
		// ACTIONS CLASS
		
		public void moveToElement(WebElement element) {
			new Actions(driver).moveToElement(element).perform();
		}

		public void doubleClick(WebElement element) {
			new Actions(driver).doubleClick(element).perform();
		}

		public void rightClick(WebElement element) {
			new Actions(driver).contextClick(element).perform();
		}
		
		public void Draganddrop(WebElement element) {
			new Actions(driver).dragAndDrop(element, element).perform();
			
		}
		 

//Checkbox
		public void clickCheckBox(WebElement webElement) {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			WebElement checkbox = wait.until(ExpectedConditions.elementToBeClickable(webElement));

			// Check if not already selected
			if (!checkbox.isSelected()) {
				checkbox.click();
			}
		}


		public static void Scrollup() {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollTo(0,0);");

		}

//Scrollupanddown
		
		
		public static void Scrollupanddown(WebElement webElement)
		{
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", webElement);
		}

	//Drag&drop
		
		public static void Dragdrop(WebElement element1,WebElement element2) {
			new Actions(driver).clickAndHold(element1).moveToElement(element2).release().perform();
		}
		
		
		public static void jsclick(WebElement element) {
			WebDriverWait wait =new WebDriverWait(driver,Duration.ofSeconds(20));
			WebElement e=wait.until(ExpectedConditions.visibilityOf(element));
			 
			JavascriptExecutor js=(JavascriptExecutor)driver;
			js.executeScript("arguments[0].scrollIntoView({block:'center'});",e);
			js.executeScript("arguments[0].click();", e);
			 
			}
		
		
		
		
		
}
