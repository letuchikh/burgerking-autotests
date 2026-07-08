package org.example.pages;

import com.codeborne.selenide.SelenideElement;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.exist;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class ProductPage {

    public String productTitle() {
        return $("[data-testid='product-title']").shouldBe(visible).getText();
    }

    public ProductPage openNutritionInfo() {
        $("[data-testid='nutritional-information-button']").click();
        nutritionModal().shouldBe(visible);
        return this;
    }

    public String nutritionModalProductName() {
        return $("[data-testid='product-name']").shouldBe(visible).getText();
    }

    public String nutritionTableText() {
        return $("[data-testid='nutrition-v1-table']").shouldBe(visible).getText();
    }

    public ProductPage closeNutritionInfo() {
        dismissCookieBannerIfPresent();
        $("[data-testid='close-button']").click();
        nutritionModal().should(disappear);
        return this;
    }

    private SelenideElement nutritionModal() {
        return $("[data-testid='nutrition-modal']");
    }

    private void dismissCookieBannerIfPresent() {
        var acceptButton = $("#onetrust-accept-btn-handler");
        if (acceptButton.is(exist, Duration.ofSeconds(1))) {
            acceptButton.click();
            $("#onetrust-banner-sdk").should(disappear, Duration.ofSeconds(5));
        }
    }
}
