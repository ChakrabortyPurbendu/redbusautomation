package pages;

import browser.Browser;
import browser.Utility;
import locators.HomePageLocators;
import org.openqa.selenium.Keys;

public class HomePage {

    public void enterFromCity() throws Exception {

        // Click input area
        Browser.driver.findElement(HomePageLocators.inputArea).click();

        // Type into focused element
        Browser.driver.switchTo().activeElement()
                .sendKeys(Utility.properties("fromCity"));

        // Select first suggestion
        Browser.driver.findElement(HomePageLocators.firstSuggestion).click();
    }

    public void enterToCity() throws Exception {

        // Redbus auto-focuses TO after FROM selection
        Browser.driver.switchTo().activeElement()
                .sendKeys(Utility.properties("toCity"));

        // Select first suggestion
        Browser.driver.findElement(HomePageLocators.firstSuggestion).click();
    }

    public void clickSearchBuses() {

        Browser.driver.findElement(HomePageLocators.searchButton).click();
    }
}
