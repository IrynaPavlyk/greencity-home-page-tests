package com.greencity.home;

import com.greencity.base.BaseTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;
import static com.greencity.util.TestData.*;

@Slf4j
public class EcoNewsTest  extends BaseTest {
    @Test
    @DisplayName("У EcoNews секції відображається картки новин гостю")
    void ecoNewsCardsAreDisplayedForGuest() {
        log.info("Перевіряємо чи картки з новинами відображаються в секції Eco News на Home Page");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));

        WebElement title = driver.findElement(ECO_NEWS_TITLE);
        log.info("Скоролимо сторінку таким чином, щоб секція Eco News була видима");
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", title);
        wait.until(ExpectedConditions.visibilityOfElementLocated(ECO_NEWS_LINK));

        log.info("Перевіряємо відображення карток з новинами");
        try {
            log.info("Явно чекаємо, поки хоча б одна картка новин стане видимою на сторінці");
            WebElement newsCard = wait.until(ExpectedConditions.visibilityOfElementLocated(ECO_NEWS_CARDS));

            assertTrue(newsCard.isDisplayed(),
                    "Eco News cards are not visible on Home Page Eco News section");
            log.info("Картки з новинами успішно відображаються");

        } catch (TimeoutException e) {
            log.error("Картки з новинами не з'явилися протягом відведеного часу: {}", e.getMessage());
            fail("Eco News cards are not visible on Home Page Eco News section. Timeout waiting for element.");
        }
    }
}