package org.example.pages;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;

public class MenuPage {

    public MenuPage checkBurger(String burgerName) {
        $("[data-testid='tile-header-" + burgerName + "']").shouldBe(visible);
        return this;
    }

    public MenuPage clickBurger(String burgerName) {
        $("[data-testid='tile-header-" + burgerName + "']").click();
        return this;
    }
}
