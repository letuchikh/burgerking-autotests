package org.example.pages;

import java.time.Duration;

import static com.codeborne.selenide.Condition.disappear;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public final class CookieBanner {

    private CookieBanner() {
    }

    public static void dismissIfPresent(Duration waitForButton) {
        var acceptButton = $("#onetrust-accept-btn-handler");
        if (acceptButton.is(visible, waitForButton)) {
            acceptButton.click();
            $("#onetrust-banner-sdk").should(disappear, Duration.ofSeconds(5));
        }
    }
}
