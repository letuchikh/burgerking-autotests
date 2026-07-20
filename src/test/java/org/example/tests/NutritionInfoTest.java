package org.example.tests;

import com.codeborne.selenide.ex.UIAssertionError;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Функциональность меню")
@Feature("Информация о КБЖУ")
@DisplayName("КБЖУ")
public class NutritionInfoTest extends BaseTest {

    private static final int MAX_ATTEMPTS = 2;

    @ParameterizedTest(name = "— \"{0}\"")
    @MethodSource("org.example.data.Burgers#stream")
    @DisplayName("Данные о КБЖУ соответствуют открытому товару")
    @Story("Соответствие данных открытому товару")
    void nutritionInfoMatchesSelectedProduct(String burgerName) {
        checkNutritionInfo(burgerName, 1);
    }

    private void checkNutritionInfo(String burgerName, int attempt) {
        try {
            menuPage.clickBurger(burgerName);
            String expectedTitle = productPage.productTitle();

            productPage.openNutritionInfo();

            assertEquals(expectedTitle, productPage.nutritionModalProductName(),
                    "Nutrition modal should show info for the product that was opened");

            String nutritionTable = productPage.nutritionTableText();
            for (String nutrient : new String[]{"Energie", "Vet", "Koolhydraten", "Eiwitten"}) {
                assertTrue(nutritionTable.contains(nutrient),
                        "Expected nutrition table to contain '" + nutrient + "', but was: " + nutritionTable);
            }

            productPage.closeNutritionInfo();
        } catch (UIAssertionError e) {
            // The site occasionally soft-reloads the SPA on the first cold navigation in a session,
            // wiping the product page state mid-flow. Retry once from a clean menu load.
            if (attempt >= MAX_ATTEMPTS) {
                throw e;
            }
            reopenMenu();
            checkNutritionInfo(burgerName, attempt + 1);
        }
    }
}
