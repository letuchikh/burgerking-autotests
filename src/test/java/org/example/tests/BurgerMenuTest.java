package org.example.tests;

import org.example.data.Burgers;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.back;
import static com.codeborne.selenide.Selenide.forward;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

public class BurgerMenuTest extends BaseTest {

    @Test
    @DisplayName("Ключевые бургеры видны в меню")
    void burgersAreVisible() {
        menuPage
                .checkBurger("whiskeymasterdouble")
                .checkBurger("barbecuemaster");
    }

    @ParameterizedTest(name = "Клик по бургеру \"{0}\" открывает страницу товара")
    @MethodSource("org.example.data.Burgers#stream")
    @DisplayName("Клик по бургеру открывает страницу товара")
    void burgerOpensProductPage(String burgerName) {
        menuPage.clickBurger(burgerName);
        $("[data-testid='product-title']").shouldBe(visible);
    }

    @ParameterizedTest(name = "Возврат из товара \"{0}\" в меню снова показывает все бургеры")
    @MethodSource("org.example.data.Burgers#stream")
    @DisplayName("Возврат из товара в меню снова показывает все бургеры")
    void backNavigationReturnsToMenuWithAllBurgers(String burgerName) {
        menuPage.clickBurger(burgerName);
        $("[data-testid='product-title']").shouldBe(visible);

        back();

        for (String name : Burgers.ALL) {
            menuPage.checkBurger(name);
        }
    }

    @Test
    @DisplayName("Переход вперед после возврата снова открывает ту же страницу товара")
    void forwardNavigationReopensProductPageAfterBack() {
        menuPage.clickBurger("whiskeymasterdouble");
        String expectedTitle = productPage.productTitle();

        back();
        menuPage.checkBurger("whiskeymasterdouble");

        forward();

        $("[data-testid='product-title']").shouldBe(visible);
        assertEquals(expectedTitle, productPage.productTitle(),
                "Forward navigation should reopen the same product page that was left via back()");
    }

    @Test
    @DisplayName("После возврата и открытия другого товара не остаются данные предыдущего товара")
    void reopeningDifferentProductAfterBackShowsFreshData() {
        menuPage.clickBurger("whiskeymasterdouble");
        String firstTitle = productPage.productTitle();

        back();
        menuPage.clickBurger("barbecuemaster");
        String secondTitle = productPage.productTitle();

        assertNotEquals(firstTitle, secondTitle,
                "Opening a different product after back() should not leak the previous product's data");
    }

    @Test
    @DisplayName("Возврат в меню работает после открытия и закрытия информации о КБЖУ")
    void backNavigationWorksAfterNutritionModalWasUsed() {
        menuPage.clickBurger("whiskeymasterdouble");
        $("[data-testid='product-title']").shouldBe(visible);

        productPage.openNutritionInfo();
        productPage.closeNutritionInfo();

        back();

        for (String name : Burgers.ALL) {
            menuPage.checkBurger(name);
        }
    }
}
