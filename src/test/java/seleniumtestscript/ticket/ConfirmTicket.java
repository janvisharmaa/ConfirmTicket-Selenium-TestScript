package seleniumtestscript.ticket;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import seleniumtestscript.objectrepository.TrainSearch;


public class ConfirmTicket {
	public static void main(String[] args) throws IOException {
		WebDriver driver= new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(12));
		driver.manage().window().maximize();
		driver.get("https://www.confirmtkt.com/");
		WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(15));
		
		//Properties Files Read
		FileInputStream file=new FileInputStream("C:\\Users\\JANVI\\OneDrive\\Desktop\\BasicSelenium\\seleniumtestscript\\src\\test\\resources\\ConfirmTkt.properties");
		Properties prop= new Properties();
		prop.load(file);
		
		String from_search=prop.getProperty("from_search");
		String input_from=prop.getProperty("input_from");
		String to_search=prop.getProperty("to_search");
		String input_to=prop.getProperty("input_to");
		
		// Pom Classes Objects
		TrainSearch trainsearch=new TrainSearch(driver);
		
		trainsearch.getFromInput().click();
		// Search Trains- From Station
		wait.until(ExpectedConditions.visibilityOf(trainsearch.getFrom())).click();
		trainsearch.getInputSearch().sendKeys(from_search);
		wait.until(ExpectedConditions.visibilityOf(trainsearch.getDiv()));
		
		for(int i = 0; i < trainsearch.getStationname().size(); i++) {
		    List<WebElement> list = trainsearch.getStationname(); // fresh list
		    WebElement element = list.get(i);

		    if(element.getText().equals(input_from)) {
		    	System.out.println("Found- From station");
		        element.click();
		        break;
		    }
		}
		
		// Search- To Station
		trainsearch.getTo().click();
		wait.until(ExpectedConditions.visibilityOf(trainsearch.getInputSearch())).sendKeys(to_search);
		wait.until(ExpectedConditions.visibilityOf(trainsearch.getDiv()));
		for(int i = 0; i < trainsearch.getStationname().size(); i++) {
		    List<WebElement> list = trainsearch.getStationname(); // fresh list
		    WebElement element = list.get(i);

		    if(element.getText().equals(input_to)) {
		    	System.out.println("Found- To station");
		        element.click();
		        
		        break;
		    }
		}
		
		trainsearch.getButton().click();
		
		
		}
}
