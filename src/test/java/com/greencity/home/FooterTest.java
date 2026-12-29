package com.greencity.home;

import com.greencity.base.BaseTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static com.greencity.util.TestData.*;

@Slf4j
public class FooterTest extends BaseTest {
    @Test
    @DisplayName("У секції Footer відображається посилання, контакти гостю")
    void linksOnSocialMediaContactsAreDisplayedForGuest() {
        log.info("Чекаємо, щоб усі елементи на Home Page підвантажилися");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));

        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(FOOTER_LOGO));
        log.info("Скоролимо сторінку таким чином, щоб секція Footer була видима");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", logo);

        log.info("Вичитуємо дані усіх елементів у Footer");
        WebElement linkEcoNews = driver.findElement(FOOTER_LINK_ECO_NEWS);
        WebElement linkEvents = driver.findElement(FOOTER_LINK_EVENTS);
        WebElement linkPlaces = driver.findElement(FOOTER_LINK_PLACES);
        WebElement linkAboutUs = driver.findElement(FOOTER_LINK_ABOUT_US);
        WebElement linkMySpace = driver.findElement(FOOTER_LINK_MY_SPACE);
        WebElement linkUBS = driver.findElement(FOOTER_LINK_UBS_COURIER);

        WebElement textFollowUs = driver.findElement(FOOTER_TEXT_FOLLOW_US);
        WebElement linkTwitter = driver.findElement(FOOTER_LINK_TWITTER);
        WebElement linkLinkedIn = driver.findElement(FOOTER_LINK_LINKEDIN);
        WebElement linkFacebook = driver.findElement(FOOTER_LINK_FACEBOOK);
        WebElement linkInstagram = driver.findElement(FOOTER_LINK_INSTAGRAM);
        WebElement linkYouTube = driver.findElement(FOOTER_LINK_YOUTUBE);

        WebElement copyright = driver.findElement(FOOTER_COPYRIGHT);
        WebElement telegramBot = driver.findElement(FOOTER_TELEGRAM_BOT);

        log.info("Перевіряємо чи усі елементи видимі");
        assertTrue(logo.isDisplayed(), "Лого не відображається");
        assertTrue(linkEcoNews.isDisplayed(), "Eco News не відображається");
        assertTrue(linkEvents.isDisplayed(), "Events не відображається");
        assertTrue(linkPlaces.isDisplayed(), "Places не відображається");
        assertTrue(linkAboutUs.isDisplayed(), "About Us не відображається");
        assertTrue(linkMySpace.isDisplayed(), "My Space не відображається");
        assertTrue(linkUBS.isDisplayed(), "UBS не відображається");
        assertTrue(textFollowUs.isDisplayed(), "Текст Follow Us не відображається");

        assertTrue(linkTwitter.isDisplayed(), "Twitter не відображається");
        assertTrue(linkLinkedIn.isDisplayed(), "LinkedIn не відображається");
        assertTrue(linkFacebook.isDisplayed(), "Facebook не відображається");
        assertTrue(linkInstagram.isDisplayed(), "Instagram не відображається");
        assertTrue(linkYouTube.isDisplayed(), "YouTube не відображається");

        assertTrue(copyright.isDisplayed(), "Copyright не відображається");
        assertTrue(telegramBot.isDisplayed(), "Telegram Bot не відображається");
    }
}
