package locators;

import org.openqa.selenium.By;

public class HomePageLocators {

    // Clickable FROM/TO area (both are same container)
    public static By inputArea =
        By.xpath("//div[contains(@class,'inputAndSwapWrapper')]");

    // First suggestion
    public static By firstSuggestion =
        By.xpath("(//div[contains(@class,'suggestion-item')])[1]");

    // Search button
    public static By searchButton =
        By.xpath("//button[@aria-label='Search buses']");
}
