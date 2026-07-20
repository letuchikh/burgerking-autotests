package org.example.tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;

import java.util.List;
import java.util.stream.Collectors;

import static com.codeborne.selenide.Selenide.executeJavaScript;
import static com.codeborne.selenide.Selenide.sleep;
import static com.codeborne.selenide.Selenide.webdriver;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Regression tests for bugs found on burgerking.nl; expected to stay red until BK fixes production.
@Epic("Известные баги сайта (регресс)")
@DisplayName("Известные баги сайта")
public class KnownIssuesTest extends BaseTest {

    @Test
    @DisplayName("БАГ: невалидный SVG-атрибут height=\"auto\" не должен вызывать ошибки в консоли")
    @Feature("Ошибки в консоли")
    @Story("Невалидный SVG height=\"auto\"")
    void noInvalidSvgHeightAttributeErrors() {
        sleep(3000);
        List<LogEntry> svgErrors = webdriver().driver().getWebDriver().manage().logs().get(LogType.BROWSER)
                .getAll().stream()
                .filter(entry -> entry.getMessage().contains("attribute height: Expected length"))
                .collect(Collectors.toList());

        assertTrue(svgErrors.isEmpty(),
                "Expected no invalid SVG height attribute console errors, but found: " + svgErrors);
    }

    @Test
    @DisplayName("БАГ: картинки бургеров на странице меню не должны иметь пустой alt")
    @Feature("Доступность")
    @Story("Alt-текст картинок меню")
    void menuTileImagesHaveDescriptiveAltText() {
        sleep(2000);
        @SuppressWarnings("unchecked")
        List<String> alts = (List<String>) executeJavaScript(
                "return Array.from(document.querySelectorAll(\"[data-testid='picture-img']\")).map(img => img.alt);"
        );
        List<String> missingAlt = alts.stream().filter(String::isBlank).collect(Collectors.toList());

        assertTrue(missingAlt.isEmpty(),
                "Expected every menu tile image to have descriptive alt text, but " + missingAlt.size()
                        + " of " + alts.size() + " images have an empty alt attribute");
    }
}
