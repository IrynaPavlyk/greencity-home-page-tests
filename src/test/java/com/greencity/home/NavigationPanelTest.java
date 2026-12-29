package com.greencity.home;

import com.greencity.base.BaseTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import  static org.junit.jupiter.api.Assertions.assertTrue;
import  static org.junit.jupiter.api.Assertions.assertEquals;
import static com.greencity.util.TestData.*;

@Slf4j
public class NavigationPanelTest extends BaseTest {
    @Test
    @DisplayName("Лінки для навігації по сторінках сайту присутні")
    void checkVisibilityOfNavigationsLinks() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));

        WebElement linkEcoNews = driver.findElement(LINK_ECO_NEWS);
        WebElement linkEvents = driver.findElement(LINK_EVENTS);
        WebElement linkPlaces = driver.findElement(LINK_PLACES);
        WebElement linkAboutUs = driver.findElement(LINK_ABOUT_US);
        WebElement linkMySpace = driver.findElement(LINK_MY_SPACE);
        WebElement linkUBS = driver.findElement(LINK_UBS_COURIER);

        log.info("Перевіряємо чи усі елементи видимі");
        assertTrue(linkEcoNews.isDisplayed(), "Eco News не відображається");
        assertTrue(linkEvents.isDisplayed(), "Events не відображається");
        assertTrue(linkPlaces.isDisplayed(), "Places не відображається");
        assertTrue(linkAboutUs.isDisplayed(), "About Us не відображається");
        assertTrue(linkMySpace.isDisplayed(), "My Space не відображається");
        assertTrue(linkUBS.isDisplayed(), "UBS не відображається");
    }

    @Test
    @DisplayName("Гість може навігуватися по сторінках сайту")
    void checkNavigationToOtherPagesFromNavigationPanel() {
        log.info("Перехід на сторінку: Eco News");
        waitForLinkToBeClickableAndClick(LINK_ECO_NEWS);
        wait.until(ExpectedConditions.urlToBe(ECO_NEWS_URL));

        assertEquals(ECO_NEWS_URL, driver.getCurrentUrl(), "Відкрилася невірна сторінка!");
        backToThePageAndWaitForThePictureToBeVisible();

        log.info("Перехід на сторінку: Events");
        waitForLinkToBeClickableAndClick(LINK_EVENTS);
        wait.until(ExpectedConditions.urlToBe(EVENTS_URL));

        assertEquals(EVENTS_URL, driver.getCurrentUrl(), "Відкрилася невірна сторінка!");
        backToThePageAndWaitForThePictureToBeVisible();

        log.info("Перехід на сторінку: Places");
        waitForLinkToBeClickableAndClick(LINK_PLACES);
        wait.until(ExpectedConditions.urlToBe(PLACES_URL));

        assertEquals(PLACES_URL, driver.getCurrentUrl(), "Відкрилася невірна сторінка!");
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(MODAL_SIGN_IN));

        assertTrue(modal.isDisplayed(), "Модальне вікно Sign In не відкрилося");
        backToThePageAndWaitForThePictureToBeVisible();

        log.info("Перехід на сторінку: About Us");
        waitForLinkToBeClickableAndClick(LINK_ABOUT_US);
        wait.until(ExpectedConditions.urlToBe(ABOUT_US_URL));

        assertEquals(ABOUT_US_URL, driver.getCurrentUrl(), "Відкрилася невірна сторінка!");
        backToThePageAndWaitForThePictureToBeVisible();

        log.info("Перехід на сторінку: My Space");
        waitForLinkToBeClickableAndClick(LINK_MY_SPACE);
        wait.until(ExpectedConditions.urlToBe(HOME_URL));

        assertEquals(HOME_URL, driver.getCurrentUrl(), "Відкрилася невірна сторінка!");
        modal = wait.until(ExpectedConditions.visibilityOfElementLocated(MODAL_SIGN_IN));

        assertTrue(modal.isDisplayed(), "Модальне вікно Sign In не відкрилося");
        backToThePageAndWaitForThePictureToBeVisible();

        log.info("Перехід на сторінку: UBS");
        waitForLinkToBeClickableAndClick(LINK_UBS_COURIER);
        wait.until(ExpectedConditions.urlToBe(UBS_URL));

        assertEquals(UBS_URL, driver.getCurrentUrl(), "Відкрилася невірна сторінка!");
    }

    void backToThePageAndWaitForThePictureToBeVisible() {
        driver.navigate().to(HOME_URL);
        // Якщо швидко піти з Places, сайт повторно відкриває Sign In уже на Home Page.
        // Перезавантаження скасовує незавершені запити, тому вікно не перекриває меню.
        driver.navigate().refresh();
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));
    }

    void waitForLinkToBeClickableAndClick(By locator) {
       WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
       element.click();
    }
}
