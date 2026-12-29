package com.greencity.util;

import org.openqa.selenium.By;

public class TestData {

    //URL
    public static final String HOME_URL = "https://www.greencity.cx.ua/#/greenCity";
    public static final String ECO_NEWS_URL = "https://www.greencity.cx.ua/#/greenCity/news";
    public static final String EVENTS_URL = "https://www.greencity.cx.ua/#/greenCity/events";
    public static final String PLACES_URL = "https://www.greencity.cx.ua/#/greenCity/places";
    public static final String ABOUT_US_URL = "https://www.greencity.cx.ua/#/greenCity/about";
    public static final String UBS_URL = "https://www.greencity.cx.ua/#/ubs";
    public static final String PROFILE_URL_REGEX = ".*/#/greenCity/profile/\\d+.*";

    // Секція Header
    public static final By LOGO_HEADER = By.cssSelector("img[alt='Image green city logo']");
    public static final By SEARCH_BUTTON = By.cssSelector("img[alt='Internal search button']");
    public static final By LANGUAGE_SWITCHER = By.cssSelector("li.lang-option > span");
    public static final By SIGN_IN_BUTTON = By.xpath("//a[contains(text(), 'Sign in')]");
    public static final By SIGN_UP_BUTTON = By.cssSelector("div.header_sign-up-btn > span");

    // Sections
    public static final By HEADER = By.cssSelector("header[aria-label='Welcome to header']");
    public static final By NAVIGATION_SECTION = By.cssSelector("nav.header_navigation-menu-left");
    public static final By SECTIONS = By.cssSelector("section");
    public static final By SECTION_STATISTICS = By.cssSelector("section#stats");
    public static final By SECTIONS_EVENTS = By.cssSelector("section#events");
    public static final By SECTIONS_RECEIVE_NEWS = By.cssSelector("section#subscription");
    public static final By SECTIONS_ADVERTISING = By.cssSelector("section#advertising");

    public static final By FOOTER = By.cssSelector("footer");

    //Navigation
    public static final By LINK_ECO_NEWS = By.cssSelector("a.url-name[href*='news']");
    public static final By LINK_EVENTS = By.cssSelector("a.url-name[href*='events']");
    public static final By LINK_PLACES = By.cssSelector("a.url-name[href*='places']");
    public static final By LINK_ABOUT_US = By.cssSelector("a.url-name[href*='about']");
    public static final By LINK_MY_SPACE = By.cssSelector("a.url-name[href*='profile']");
    public static final By LINK_UBS_COURIER = By.cssSelector("a.url-name[href*='ubs']");

    // Advertising info
    public static final By ADVERTISING_TITLE = By.cssSelector("#main-content > h1");
    public static final By ADVERTISING_TEXT = By.cssSelector("#main-content h1 + p");
    public static final By ADVERTISING_PICTURE = By.id("guy-image");
    public static final By ADVERTISING_CTA_BUTTON = By.cssSelector("div#main-content button.primary-global-button.btn");

    // Statistics: Eco bag
    public static final By STATISTICS_ECO_BAG_TITLE = By.cssSelector("#stats > h2");
    public static final By STATISTICS_ECO_BAG_PICTURE = By.cssSelector("img[src='assets/img/habit-pic-bag.png']");
    public static final By STATISTICS_ECO_BAG_TEXT = By.xpath("//h3[contains(text(), 'Did not take')]");
    public static final By STATISTICS_ECO_BAG_NUMBER = By.xpath("//h3[contains(text(), 'Did not take')]/span");
    public static final By STATISTICS_ECO_BAG_TEXT_WITH_QUESTION = By.xpath("//p[contains(text(), 'packages')]");
    public static final By STATISTICS_ECO_BAG_CTA_BUTTON = By.xpath(
            "//p[contains(text(), 'packages')]/following-sibling::button");
    public static final By STATISTICS_ECO_BAG_MAP_PICTURE = By.xpath(
            "//a[contains(text(), 'eco-bags')]/preceding-sibling::img");
    public static final By STATISTICS_ECO_BAG_LINK_TEXT = By.xpath("//a[contains(text(), 'eco-bags')]");

    // Statistics: Cups
    public static final By STATISTICS_CUPS_PICTURE = By.cssSelector("img[src='assets/img/habit-pic-cup.png']");
    public static final By STATISTICS_CUPS_TEXT = By.xpath("//h3[contains(text(), 'Did not throw')]");
    public static final By STATISTICS_CUPS_NUMBER = By.xpath("//h3[contains(text(), 'Did not throw')]/span");
    public static final By STATISTICS_CUPS_TEXT_WITH_QUESTION = By.xpath(
            "//div[@class='content-wrapper']/following::p[contains(text(), ' cups')]");
    public static final By STATISTICS_CUPS_CTA_BUTTON = By.xpath(
            "//p[contains(text(), 'many cups')]/following-sibling::button");
    public static final By STATISTICS_CUPS_MAP_PICTURE = By.xpath(
            "//a[contains(text(), 'in your cup')]/preceding-sibling::img");
    public static final By STATISTICS_CUPS_LINK_TEXT = By.xpath("//a[contains(text(), 'in your cup')]");

    // Eco News
    public static final By ECO_NEWS_TITLE = By.cssSelector("#events h2");
    public static final By ECO_NEWS_LINK = By.cssSelector(".eco-events a[href='#/greenCity/news']");
    public static final By ECO_NEWS_CARDS = By.cssSelector("div.list-gallery"); // there is no card on Home Page

    //Receiving eco news
    public static final By RECEIVING_ECO_NEWS_TITLE = By.cssSelector("div#form-wrapper h2");
    public static final By RECEIVING_ECO_NEWS_TEXT = By.cssSelector("#form-wrapper > h2 + p");
    public static final By RECEIVING_ECO_NEWS_ERROR = By.id("validation-error");
    public static final By RECEIVING_ECO_NEWS_EMAIL = By.cssSelector("input[type='email']");
    public static final By RECEIVING_ECO_NEWS_SUBSCRIBE_BUTTON = By.cssSelector(
            "input[type='email'] + p + button.primary-global-button");
    public static final By RECEIVING_ECO_NEWS_QR_CODE = By.cssSelector("#qr-code-wrapper > img");
    public static final By SNACK_BAR = By.cssSelector(".mat-mdc-snack-bar-action");

    //Footer
    public static final By FOOTER_LOGO = By.cssSelector("img[alt='GreenCity home']");
    public static final By FOOTER_LINK_ECO_NEWS = By.cssSelector("a[class='footer_link-item'][href='#/greenCity/news']");
    public static final By FOOTER_LINK_EVENTS = By.cssSelector("a[class='footer_link-item'][href='#/greenCity/events']");
    public static final By FOOTER_LINK_PLACES = By.cssSelector("a[class='footer_link-item'][href='#/greenCity/places']");
    public static final By FOOTER_LINK_ABOUT_US = By.cssSelector("a[class='footer_link-item'][href='#/greenCity/about']");
    public static final By FOOTER_LINK_MY_SPACE = By.cssSelector("a[class='footer_link-item'][href='#/greenCity/profile/not_signed-in']");
    public static final By FOOTER_LINK_UBS_COURIER = By.cssSelector("a[class='footer_link-item'][href='#/ubs']");
    public static final By FOOTER_TEXT_FOLLOW_US  = By.cssSelector(".footer_follow-us > p >  span");

    public static final By FOOTER_LINK_TWITTER  = By.xpath("//img[@alt='Twitter link']/parent::a");
    public static final By FOOTER_LINK_LINKEDIN = By.xpath("//img[@alt='LinkedIn link']/parent::a");
    public static final By FOOTER_LINK_FACEBOOK = By.xpath("//img[@alt='Facebook link']/parent::a");
    public static final By FOOTER_LINK_INSTAGRAM = By.xpath("//img[@alt='Instagram link']/parent::a");
    public static final By FOOTER_LINK_YOUTUBE = By.xpath("//img[@alt='YouTube link']/parent::a");

    public static final By FOOTER_COPYRIGHT = By.id("copyright-label");
    public static final By FOOTER_TELEGRAM_BOT = By.cssSelector(".chat-pop-up");

    //Sign-in form
    public static final By MODAL_SIGN_IN = By.cssSelector(".mdc-dialog__container");
    public static final By EMAIL = By.id("email");
    public static final By PASSWORD = By.id("password");
    public static final By BUTTON_SIGN_IN_MODAL = By.cssSelector("button[type='submit']");
    public static final By CLOSE_BUTTON = By.cssSelector("a[aria-label='close form button']");

    //Adaptiveness of the Home Page
    public static final By DESKTOP_HEADER_MENU = By.cssSelector("nav.header_navigation-menu-left");
    public static final By BURGER_HEADER_MENU = By.cssSelector("li.header_burger-btn");

    //Expected title, text, links
    public static final String TITLE_RECEIVE_ECO_NEWS = "Receive interesting news";
    public static final String TEXT_RECEIVE_ECO_NEWS = "Subscribe for our newsletter and always be up to date with" +
            " news and updates";
    public static final String ECO_BAGS_LINK_TEXT = "you can buy eco-bags here";
    public static final String CUPS_LINK_TEXT = "places that make a discount on a drink in your cup";

    //Profile
    public static final By USER_NAME = By.cssSelector("ul#header_user-wrp > li.body-2.user-name");
    public static final By SIGN_OUT = By.xpath("//ul[@class='dropdown-list drop-down-item']" +
            "//a[contains(text(), ' Sign out ')]");
    public static final By DROP_DOWN = By.cssSelector("ul.dropdown-list.drop-down-item");
    public static final By APP_HEADER = By.cssSelector("app-profile-header");
}
