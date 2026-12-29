package com.greencity.home;

import com.greencity.base.BaseTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static com.greencity.util.TestData.*;

@Slf4j
public class HeaderTest extends BaseTest {
    @Test
    @DisplayName("У секції Header відображається лого, кнопки входу/реєстрації, перемикач мови гостю")
    void headerHasLogoRegistrationButtonsLanguageSwitchButton() {
        log.info("Чекаємо, щоб усі елементи на Home Page підвантажилися");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));

        log.info("Вичитуємо дані усіх елементів у Header");
        WebElement logo = wait.until(ExpectedConditions.visibilityOfElementLocated(LOGO_HEADER));
        WebElement searchButton = driver.findElement(SEARCH_BUTTON);
        WebElement languageSwitcher = driver.findElement(LANGUAGE_SWITCHER);
        WebElement signInButton = driver.findElement(SIGN_IN_BUTTON);
        WebElement signUpButton = driver.findElement(SIGN_UP_BUTTON);

        log.info("Перевіряємо чи усі елементи видимі");
        assertTrue(logo.isDisplayed(), "Лого не відображається");
        assertTrue(searchButton.isDisplayed(), "Search Button не відображається");
        assertTrue(languageSwitcher.isDisplayed(), "Language Switcher не відображається");
        assertTrue(signInButton.isDisplayed(), "Sign In Button не відображається");
        assertTrue(signUpButton.isDisplayed(), "Sign Up Button не відображається");
    }
}
