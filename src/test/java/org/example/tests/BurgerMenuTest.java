package org.example.tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.back;

public class BurgerMenuTest extends BaseTest {

    private static final String[] ALL_BURGERS = {
            "whiskeymaster",
            "whiskeymasterdouble",
            "veggiewhiskeymaster",
            "veggiewhiskeymasterdouble",
            "barbecuemaster",
            "barbecuemasterdouble",
            "veggiebarbecuemaster",
            "veggiebarbecuemasterdouble"
    };

    @Test
    @DisplayName("Ключевые бургеры видны в меню")
    void burgersAreVisible() {
        menuPage
                .checkBurger("whiskeymasterdouble")
                .checkBurger("barbecuemaster");
    }

    @ParameterizedTest(name = "Клик по бургеру \"{0}\" открывает страницу товара")
    @ValueSource(strings = {
            "whiskeymaster",
            "whiskeymasterdouble",
            "veggiewhiskeymaster",
            "veggiewhiskeymasterdouble",
            "barbecuemaster",
            "barbecuemasterdouble",
            "veggiebarbecuemaster",
            "veggiebarbecuemasterdouble"
    })
    @DisplayName("Клик по бургеру открывает страницу товара")
    void burgerOpensProductPage(String burgerName) {
        menuPage.clickBurger(burgerName);
        $("[data-testid='product-title']").shouldBe(visible);
    }

    @Test
    @DisplayName("Возврат из товара в меню снова показывает все бургеры")
    void backNavigationReturnsToMenuWithAllBurgers() {
        menuPage.clickBurger("whiskeymasterdouble");
        $("[data-testid='product-title']").shouldBe(visible);

        back();

        for (String burgerName : ALL_BURGERS) {
            menuPage.checkBurger(burgerName);
        }
    }
}
