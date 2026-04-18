package seleniumtestscript.objectrepository;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrainSearch {
	public TrainSearch(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//input[@id='source-station']")
	private WebElement from_input;

	@FindBy(xpath="//p[text()='From']")
	private WebElement from;

	@FindBy(xpath="//input[@placeholder='Search for a station/city']")
	private WebElement input_search;

	@FindBy(xpath="//div[@class='mb-30 px-20']")
	private WebElement div;

	@FindBy(xpath="//p[@class='body-md mb-[3px]']")
	private List<WebElement> stationname;

	@FindBy(xpath="//p[text()='To']")
	private WebElement to;

	@FindBy(xpath="//button[text()='SEARCH']")
	private WebElement button;

	//getters
	public WebElement getFromInput() {
		return from_input;
	}

	public WebElement getFrom() {
		return from;
	}

	public WebElement getInputSearch() {
		return input_search;
	}

	public WebElement getDiv() {
		return div;
	}

	public List<WebElement> getStationname() {
		return stationname;
	}

	public WebElement getTo() {
		return to;
	}

	public WebElement getButton() {
		return button;
	}
}
