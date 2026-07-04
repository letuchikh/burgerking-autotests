package org.example.tests;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class BurgerMenuTest extends BaseTest {

    @Test
    void burgersAreVisible() {
        menuPage
                .checkBurger("whiskeymasterdouble")
                .checkBurger("barbecuemaster");
    }

    @ParameterizedTest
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
    void burgerOpensProductPage(String burgerName) {
        menuPage.clickBurger(burgerName);
        $("[data-testid='product-title']").shouldBe(visible);
    }
}
