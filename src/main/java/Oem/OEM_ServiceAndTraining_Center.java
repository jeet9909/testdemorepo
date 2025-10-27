package Oem;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.aventstack.extentreports.model.Test;

import Abstract.abstractClass;

public class OEM_ServiceAndTraining_Center extends abstractClass {

	private WebDriver driver;
//	public WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(90));

	public OEM_ServiceAndTraining_Center(WebDriver driver) {
		PageFactory.initElements(driver, this);
		this.driver = driver;
	}

}
