package com.greencity.home;

import com.greencity.base.BaseTest;
import com.greencity.util.Credentials;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static com.greencity.util.TestData.*;

@Slf4j
public class ReceiveEcoNewsTest extends BaseTest {

    @Test
    @DisplayName("Текст і тайтл є коректними")
    void checkTextAndTitleOfReceiveEcoNewsSection() {
        log.info("Перевіряємо чи Текст і тайтл є коректними");
        WebElement title = driver.findElement(RECEIVING_ECO_NEWS_TITLE);
        WebElement text = driver.findElement(RECEIVING_ECO_NEWS_TEXT);

        assertEquals(TITLE_RECEIVE_ECO_NEWS, title.getText(), "Назва Title не є коректною");
        assertEquals(TEXT_RECEIVE_ECO_NEWS, text.getText(), "Текст не є коректним");
    }

    @ParameterizedTest
    @DisplayName("Поле email валідує коректність введеного email")
    @ValueSource(strings = {"\t", "\n", "invalid-email", "123@123.123", "test user@example.com",
            "test.user@com", "test.user@example", "#", "!", "%", "&", "_"})
    void emailFieldRejectsInvalidEmail(String invalidEmail) {
        log.info("Running scenario with invalid email: '{}'", invalidEmail);

        WebElement email = driver.findElement(RECEIVING_ECO_NEWS_EMAIL);

        log.info("Скоролимо сторінку таким чином, щоб секція з email була видима");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", email);

        email.clear();
        email.sendKeys(invalidEmail);

        WebElement button = driver.findElement(RECEIVING_ECO_NEWS_SUBSCRIBE_BUTTON);
        button.click();

        WebElement error = driver.findElement(RECEIVING_ECO_NEWS_ERROR);

        assertTrue(error.isDisplayed(), "Поле email не валідує не коректний email: " + invalidEmail);
    }

    @Test
    @DisplayName("QRCode відображається гостю")
    void qrCodeIsPresent() {
        WebElement qrCode = driver.findElement(RECEIVING_ECO_NEWS_QR_CODE);

        assertTrue(qrCode.isDisplayed(), "QR Code не відображається гостю");
    }

    @Test
    @DisplayName("Поле email дозволяє гостю ввести дані після кліку")
    void emailFieldIsEditableAfterClick() {
        WebElement email = driver.findElement(RECEIVING_ECO_NEWS_EMAIL);
        log.info("Скоролимо сторінку таким чином, щоб секція з email була видима");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", email);
        email.click();
        email.sendKeys("test@example.com");

        assertEquals("test@example.com", email.getDomProperty("value"),
                "Поле email не дозволяє вводити дані після кліку");
    }

    @Test
    @DisplayName("Перевіряємо підписку на новини")
    void emailFieldCheckSubscription() {
        String subscribedEmail = Credentials.email();

        log.info("Вводимо дані email користувача, який вже підписався на новини");
        WebElement email = driver.findElement(RECEIVING_ECO_NEWS_EMAIL);
        log.info("Скоролимо сторінку таким чином, щоб секція з email була видима");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", email);
        email.clear();
        email.sendKeys(subscribedEmail);

        WebElement button = driver.findElement(RECEIVING_ECO_NEWS_SUBSCRIBE_BUTTON);
        button.click();

        WebElement snackBar = wait.until(ExpectedConditions.visibilityOfElementLocated(SNACK_BAR));

        assertTrue(snackBar.isDisplayed(), "Поле email не перевіряє чи користувач вже підписався на новини!");
    }
}
