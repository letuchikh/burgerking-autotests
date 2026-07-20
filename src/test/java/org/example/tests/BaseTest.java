package org.example.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.example.pages.CookieBanner;
import org.example.pages.MenuPage;
import org.example.pages.ProductPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.open;

public class BaseTest {

    private static final String MENU_URL = "https://www.burgerking.nl/menu/section-768cbd77-b5bf-48a5-975e-8a0a425347e1";
    private static final long TIMEOUT_MS = 15000;

    MenuPage menuPage = new MenuPage();
    ProductPage productPage = new ProductPage();

    @BeforeAll
    static void setUpAllure() {
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    void setUp() {
        Configuration.timeout = TIMEOUT_MS;
        reopenMenu();
    }

    protected void reopenMenu() {
        open(MENU_URL);
        CookieBanner.dismissIfPresent(Duration.ofSeconds(5));
    }
}
