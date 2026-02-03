package testcases;

import browser.Browser;
import pages.HomePage;

public class Demo {

    public static void main(String[] args) throws Exception {

        Browser.openBrowser();
        System.out.println("Browser opened successfully");

        Browser.navigate("Bus Booking Online and Train Tickets at Lowest Price - redBus");
        System.out.println("Navigating to the webpage");

        HomePage home = new HomePage();

        home.enterFromCity();
        home.enterToCity();
        home.clickSearchBuses();
        
    }
}
