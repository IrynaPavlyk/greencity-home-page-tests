# GreenCity Home Page UI Tests

Automated UI tests for the Home Page of [GreenCity](https://www.greencity.cx.ua/#/greenCity).
Final project of a test automation course at SoftServe Academy (July 2026).

## Tech stack

Java 21, Selenium WebDriver 4, JUnit 5, Maven, Lombok, SLF4J + Log4j 2

## What is covered

24 test methods:

| Test class | What it checks |
|---|---|
| `HomePageMarkingTest` | Page sections, scrolling, desktop and mobile layout |
| `HeaderTest` | Logo, search, language switcher, sign in and sign up buttons |
| `NavigationPanelTest` | Navigation links and the pages they open |
| `AdvertisingInfoTest` | Advertising block, CTA button for a guest and a signed-in user |
| `StatisticsTest` | Eco bags and cups blocks, CTA buttons, map links |
| `EcoNewsTest` | News cards for a guest |
| `ReceiveEcoNewsTest` | Newsletter form, email validation (parameterized), QR code |
| `FooterTest` | Links, social media, copyright |

## How to run

You need JDK 21 or newer, Maven and Google Chrome. Selenium Manager finds the driver automatically.

```bash
mvn test
```

Two tests need a GreenCity test account. Set these environment variables before the run:

| Variable | Used by |
|---|---|
| `GREENCITY_EMAIL` | Sign-in test and newsletter test (the email must already be subscribed) |
| `GREENCITY_PASSWORD` | Sign-in test |

Without them these two tests are skipped. Never commit real credentials.

Logs are written to `logs/app.log`. Screenshots of failed tests are saved to `target/screenshots`.

## Known failing checks

Checked on 29 December 2026. These 4 tests describe the expected behaviour, so they are kept, and `mvn test` ends with `BUILD FAILURE` because of them:

- the advertising block is displayed, but the page has no separate Advertising section (two tests fail because of this);
- news cards are not displayed in the Eco News section for a guest: the section contains only a title and a link;
- the statistics title does not show the number of registered users ("There are of us and today we").

## Known site issue

If a guest opens Places and quickly returns to the Home Page, the sign-in window opens again on the Home Page and covers the menu.
`NavigationPanelTest` reloads the Home Page between steps to stay stable.
