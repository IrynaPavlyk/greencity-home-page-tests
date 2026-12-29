package com.greencity.home;

import com.greencity.base.BaseTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static com.greencity.util.TestData.*;

@Slf4j
public class HomePageMarkingTest extends BaseTest {
    @Test
    @DisplayName("Сім секцій відображається гостю")
        // As per User Story US-D — Marking of Home page - there should be 7 section, not 8!
    void allSevenSectionsArePresent() {
        log.info("Перевіряємо чи усі 7 секцій відображаються на Home Page");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));
        int count = 0;

        List<WebElement> header = driver.findElements(HEADER);
        List<WebElement> navigationSection = driver.findElements(NAVIGATION_SECTION);
        List<WebElement> sections = driver.findElements(SECTIONS);
        List<WebElement> footer = driver.findElements(FOOTER);
        WebElement sectionEvent = driver.findElement(SECTIONS_EVENTS);
        WebElement sectionReceiveNews = driver.findElement(SECTIONS_RECEIVE_NEWS);
        WebElement sectionStatistics = driver.findElement(SECTION_STATISTICS);


        assertEquals(1, header.size(), "На Home Page немає секції Header");
        count += 1;
        assertEquals(1, navigationSection.size(), "На Home Page немає секції Navigation");
        count += 1;
        assertTrue(sectionEvent.isDisplayed(), "Секція Events не відображається!");
        count += 1;
        assertTrue(sectionReceiveNews.isDisplayed(), "Секція Receive Eco News не відображається!");
        count += 1;
        assertTrue(sectionStatistics.isDisplayed(), "Секція Statistics не відображається!");
        count += 1;
        assertEquals(1, footer.size(), "На Home Page немає секції Footer");
        count += 1;

        assertEquals(4, sections.size(), "На Home Page немає секції Advertising info!");
        assertEquals(7, count, "Home Page Не містить 7 секцій. Перевірка не успішна.");
    }

    @Test
    @DisplayName("Сторінка скролиться вгору/вниз")
    void pageIsScrollable() {
        log.info("Перевіряємо чи сторінка скролиться вниз");
        log.info("Чекаємо, щоб усі елементи підвантажилися");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));

        log.info("1. Отримуємо початкову позицію (зазвичай 0)");
        long initialPosition = (long) js.executeScript("return window.scrollY;");

        log.info("2. Скролимо вниз на 500 пікселів");
        js.executeScript("window.scrollBy(0, 500);");
        wait.until(ExpectedConditions.visibilityOfElementLocated(STATISTICS_ECO_BAG_TITLE));
        log.info("3. Отримуємо нову позицію після скролу");
        long positionAfterScrollDown = (long) js.executeScript("return window.scrollY;");

        log.info(" Перевіряємо, що нова координата більша за початкову");
        assertTrue(positionAfterScrollDown > initialPosition, "Сторінка не проскролилася вниз!");

        log.info("Перевіряємо чи сторінка скролиться вгору");
        log.info("4. Отримуємо початкову позицію (зазвичай 0)");
        long initialPositionDown = (long) js.executeScript("return window.scrollY;");

        log.info("5. Скролимо назад вгору на 500 пікселів");
        js.executeScript("window.scrollBy(0, -500);");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));
        long positionAfterScrollUp = (long) js.executeScript("return window.scrollY;");

        log.info("Перевіряємо, що повернулися до початкової позиції");
        assertTrue(positionAfterScrollUp < initialPositionDown, "Сторінка не проскролилася вгору!");
    }

    @Test
    @DisplayName("Сторінка є адаптивною")
    void pageIsAdaptive() {
        log.info("Чекаємо, щоб усі елементи підвантажилися");
        wait.until(ExpectedConditions.visibilityOfElementLocated(ADVERTISING_PICTURE));

        log.info("1. Встановлюємо мобільне розширення");
        driver.manage().window().setSize(new Dimension(375, 812));

        log.info("2. Перевіряємо, що десктопне меню стало прихованим");
        WebElement desktopMenu = driver.findElement(DESKTOP_HEADER_MENU);
        assertFalse(desktopMenu.isDisplayed(), "Десктопне меню все ще видиме на мобільному екрані!");

        log.info("3. Перевіряємо, що з'явилася мобільна кнопка «Гамбургер»");
        WebElement burgerMenuButton = driver.findElement(BURGER_HEADER_MENU);
        assertTrue(burgerMenuButton.isDisplayed(), "Мобільна кнопка меню не з'явилася!");

        log.info("4. Встановлюємо Десктоп (Full HD) розширення");
        driver.manage().window().setSize(new Dimension(1920, 1080));

        log.info("5. Перевіряємо, що десктопне меню стало видимим");
        assertTrue(desktopMenu.isDisplayed(), "Десктопне меню все ще не відображається на екрані!");

        log.info("6. Перевіряємо, що мобільна кнопка «Гамбургер» вже не відображається");
        assertFalse(burgerMenuButton.isDisplayed(), "Мобільна кнопка меню все ще відображається на екрані!");
    }
}
