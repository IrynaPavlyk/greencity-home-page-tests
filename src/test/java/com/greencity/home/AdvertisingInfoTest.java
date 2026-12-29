package com.greencity.home;

import com.greencity.base.BaseTest;
import com.greencity.util.Credentials;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static com.greencity.util.TestData.*;
import static org.junit.jupiter.api.Assertions.*;

@Slf4j
public class AdvertisingInfoTest extends BaseTest {
    @Test
    @DisplayName("Advertising секція відображається гостю")
    void advertisingSectionHasTitleTextPictureButton() {
        //Act
        log.info("Running test to check presence of Advertising section");
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_TITLE));
        WebElement text = driver.findElement(ADVERTISING_TEXT);
        WebElement picture = wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));
        WebElement buttonCTA = driver.findElement(ADVERTISING_CTA_BUTTON);

        //Assert
        assertTrue(title.isDisplayed(), "Title Advertising секції не відображається!");
        assertTrue(text.isDisplayed(), "Текст не відображається!");
        assertTrue(picture.isDisplayed(), "Зображення не відображається!");
        assertTrue(buttonCTA.isDisplayed(), "Кнопка СТА не відображається!");

        try {
            log.info("Явно чекаємо, чи секція стане видимою на сторінці");
            WebElement section = wait.until(ExpectedConditions.visibilityOfElementLocated(SECTIONS_ADVERTISING));

            assertTrue(section.isDisplayed(), "Секція Advertising не відображається!");

        } catch (TimeoutException e) {
            log.error("Секція не з'явилася протягом відведеного часу: {}", e.getMessage());
            fail("Секція Advertising не відображається!");
        }

    }

    @Test
    @DisplayName("Після натискання кнопки СТА відкривається форма логування для гостя")
    void startTrackingAsGuestOpensLoginForm() {
        //Act
        log.info(" Advertising section: " +
                "Running test to check that registration modal window is displayed after click on CTA button");
        WebElement buttonCTA = driver.findElement(ADVERTISING_CTA_BUTTON);
        buttonCTA.click();

        WebElement form = wait.until(ExpectedConditions.visibilityOfElementLocated(MODAL_SIGN_IN));

        //Assert
        assertTrue(form.isDisplayed(), "Sign in форма не відображається");
    }

    @Test
    @DisplayName("Після натискання кнопки СТА відкривається Profile для зареєстрованого користувача")
    void startTrackingAsRegisteredUserOpensProfilePage() {
        //Arrange
        String userEmail = Credentials.email();
        String userPassword = Credentials.password();

        log.info(" Advertising section: " +
                "Login (Sign in) as a user");
        WebElement signIn = driver.findElement(SIGN_IN_BUTTON);
        signIn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(MODAL_SIGN_IN));

        log.info("Type email");
        WebElement email = driver.findElement(EMAIL);
        email.clear();
        email.sendKeys(userEmail);

        log.info("Type password");
        WebElement password = driver.findElement(PASSWORD);
        password.sendKeys(userPassword);

        log.info("Click Sign in button on modal");
        WebElement buttonSignIn = wait.until(ExpectedConditions.visibilityOfElementLocated(BUTTON_SIGN_IN_MODAL));
        buttonSignIn.click();

        log.info("Wait for Profile page is downloaded");
        wait.until(ExpectedConditions.visibilityOfElementLocated(USER_NAME));

        log.info("Navigate back to the Home page");
        driver.navigate().to(HOME_URL);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));

        //Act
        log.info(" Advertising section: " +
                "Check that profile opens after click on CTA button");
        WebElement buttonCTA = wait.until(ExpectedConditions.elementToBeClickable(ADVERTISING_CTA_BUTTON));
        buttonCTA.click();
        wait.until(ExpectedConditions.urlMatches(PROFILE_URL_REGEX));
        WebElement profileHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(APP_HEADER));

        //Assert
        assertTrue(profileHeader.isDisplayed(), "Сторінка Profile не відкрилася!");

        //Log out
        log.info("Perform logout. Clear post-conditions.");
        WebElement user_name = driver.findElement(USER_NAME);
        user_name.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(DROP_DOWN));

        WebElement signOut = wait.until(ExpectedConditions.elementToBeClickable(SIGN_OUT));
        signOut.click();
    }
}
