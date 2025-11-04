package be.stijnv.pages.helpers;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebElement;

public class PageActions {

    public static void click (WebElement element) {
        element.click();
    }

    public static void type (WebElement element, String input) {
        element.click();
        element.sendKeys(input);
    }

    public static void assertWebElementPresent (WebElement element) {
        Assertions.assertTrue(element.isDisplayed());
    }

    public static void assertElementText(WebElement element, String expectedText) {
        Assertions.assertTrue(element.getText().equalsIgnoreCase(expectedText));
    }

}
