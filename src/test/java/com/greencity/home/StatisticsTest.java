package com.greencity.home;
import com.greencity.base.BaseTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static com.greencity.util.TestData.*;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Slf4j
class StatisticsTest extends BaseTest {

    @Test
    @DisplayName("Секція статистики відображається гостю")
    void statisticsSectionIsVisibleToGuest() {
        log.info("Вичитуємо дані про секцію і заголовок");
        WebElement section = driver.findElement(SECTION_STATISTICS);
        WebElement title = driver.findElement(STATISTICS_ECO_BAG_TITLE);

        assertTrue(section.isDisplayed(),
                "Секція статистики не відображається гостю!");
        assertTrue(title.isDisplayed(),
                "Заголовок зі секції статистики не відображається гостю!");

    }

    @Test
    @DisplayName("Title містить число зареєстрованих користувачів")
    void statisticsTitleShowsRegisteredUsersCount() {
        log.info("Вичитуємо дані зі заголовку");
        WebElement title = driver.findElement(STATISTICS_ECO_BAG_TITLE);
        String titleText = title.getText();

        assertTrue(titleText.matches(".*\\d+.*"),
                "Заголовок '" + titleText + "' не відображає число зареєстрованих користувачів для гостя!");
    }

    @Test
    @DisplayName("Підсекція Eco bag містить усі елементи (picture, число, кнопка, посилання на Map)")
    void ecoBagSubsectionHasAllElements() {
        log.info("Вичитуємо усі дані з підсекції Eco bag");
        WebElement picture = wait.until(ExpectedConditions.
                visibilityOfElementLocated(STATISTICS_ECO_BAG_PICTURE));
        WebElement number = driver.findElement(STATISTICS_ECO_BAG_NUMBER);
        WebElement button = driver.findElement(STATISTICS_ECO_BAG_CTA_BUTTON);
        WebElement linkToMap = driver.findElement(STATISTICS_ECO_BAG_LINK_TEXT);
        WebElement linkToMapPicture = driver.findElement(STATISTICS_ECO_BAG_MAP_PICTURE);
        String textOfLink = linkToMap.getText();

        assertTrue(picture.isDisplayed(), "Picture не відображається гостю!");
        assertTrue(number.isDisplayed(), "Number не відображається гостю!");
        assertTrue(button.isDisplayed(), "Button не відображається гостю!");
        assertTrue(linkToMap.isDisplayed(), "Посилання на Map не відображається гостю!");
        assertTrue(linkToMapPicture.isDisplayed(), "Іконка з Map не відображається гостю!");
        assertEquals(ECO_BAGS_LINK_TEXT, textOfLink, "Текст з лінка не коректний");
    }

    @Test
    @DisplayName("Підсекція Cups містить усі елементи (picture, число, кнопка, посилання на Map)")
    void cupsSubsectionHasAllElements() {
        log.info("Вичитуємо усі дані з підсекції Cups");
        WebElement picture = wait.until(ExpectedConditions.
                visibilityOfElementLocated(STATISTICS_CUPS_PICTURE));
        WebElement number = driver.findElement(STATISTICS_CUPS_NUMBER);
        WebElement button = driver.findElement(STATISTICS_CUPS_CTA_BUTTON);
        WebElement linkToMap = driver.findElement(STATISTICS_CUPS_LINK_TEXT);
        WebElement linkToMapPicture = driver.findElement(STATISTICS_CUPS_MAP_PICTURE);
        String textOfLink = linkToMap.getText();

        assertTrue(picture.isDisplayed(), "Picture не відображається гостю!");
        assertTrue(number.isDisplayed(), "Number не відображається гостю!");
        assertTrue(button.isDisplayed(), "Button не відображається гостю!");
        assertTrue(linkToMap.isDisplayed(), "Посилання на Map не відображається гостю!");
        assertTrue(linkToMapPicture.isDisplayed(), "Іконка з Map не відображається гостю!");
        assertEquals(CUPS_LINK_TEXT, textOfLink, "Текст з лінка не коректний");
    }

    @Test
    @DisplayName("Statistics: EcoBags: Клік по CTA гостем відкриває форму реєстрації")
    void startTrackingAsGuestOpensRegistrationFormEcoBags() {
        log.info("EcoBags: Check that registration modal window is displayed after click on CTA button");
        WebElement buttonCTAEcoBag = wait.until(ExpectedConditions.
                visibilityOfElementLocated(STATISTICS_ECO_BAG_CTA_BUTTON));
        buttonCTAEcoBag.click();

        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(MODAL_SIGN_IN));

        assertTrue(form.isDisplayed(), "Sign in форма не відображається");

        // Post-Conditions
        log.info("Закриваємо модальне Sign In вікно");
        WebElement closeButton = driver.findElement(CLOSE_BUTTON);
        closeButton.click();
    }

    @Test
    @DisplayName("Statistics: Cups: Клік по CTA гостем відкриває форму реєстрації")
    void startTrackingAsGuestOpensRegistrationFormCups() {
        log.info("Cups: Check that registration modal window is displayed after click on CTA button");
        WebElement buttonCTACups = wait.until(ExpectedConditions.
                visibilityOfElementLocated(STATISTICS_CUPS_CTA_BUTTON));
        buttonCTACups.click();

        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(MODAL_SIGN_IN));

        assertTrue(form.isDisplayed(), "Sign in форма не відображається");

        // Post-Conditions
        log.info("Закриваємо модальне Sign In вікно");
        WebElement closeButton = driver.findElement(CLOSE_BUTTON);
        closeButton.click();
    }

    @Test
    @DisplayName("EcoBags: Текст-посилання веде на сторінку Map")
    void mapHyperlinkNavigatesToUBSPageEcoBags() {
        log.info("EcoBags: Перевіряємо навігацію на сторінку Map");
        WebElement linkToMap = wait.until(ExpectedConditions.
                visibilityOfElementLocated(STATISTICS_ECO_BAG_LINK_TEXT));
        linkToMap.click();

        wait.until(ExpectedConditions.urlToBe(UBS_URL));

        assertEquals(UBS_URL, driver.getCurrentUrl(), "Відкрилася невірна сторінка!");

        //Clear Post-conditions
        log.info("Навігуємося на Home Page");
        driver.navigate().to(HOME_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));
    }

    @Test
    @DisplayName("Cups: Текст-посилання веде на сторінку Map")
    void mapHyperlinkNavigatesToUBSPageCups() {
        log.info("Cups: Перевіряємо навігацію на сторінку Map");
        WebElement linkToMap = wait.until(ExpectedConditions.
                visibilityOfElementLocated(STATISTICS_CUPS_LINK_TEXT));
        linkToMap.click();

        wait.until(ExpectedConditions.urlToBe(UBS_URL));

        assertEquals(UBS_URL, driver.getCurrentUrl(), "Відкрилася невірна сторінка!");

        //Clear Post-conditions
        log.info("Навігуємося на Home Page");
        driver.navigate().to(HOME_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));
    }
}
