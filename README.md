# Burger King NL — Autotests

[![CI](https://github.com/letuchikh/burgerking-autotests/actions/workflows/ci.yml/badge.svg)](https://github.com/letuchikh/burgerking-autotests/actions/workflows/ci.yml)

UI-автотесты для раздела меню [burgerking.nl](https://www.burgerking.nl/menu/section-768cbd77-b5bf-48a5-975e-8a0a425347e1) на Selenide + JUnit 5, с отчётами Allure.

## Стек

- Java 17
- [Selenide](https://selenide.org/) 7.3.2 (обёртка над Selenium WebDriver)
- JUnit 5 (Jupiter)
- Allure (allure-junit5 + allure-selenide) для отчётов
- Maven

## Структура проекта

```
src/test/java/org/example
├── pages/
│   ├── MenuPage.java       # страница меню: проверка и клик по плиткам бургеров
│   └── ProductPage.java    # страница товара: заголовок, модалка КБЖУ
└── tests/
    ├── BaseTest.java           # общий сетап: открытие меню, dismiss cookie-баннера
    ├── BurgerMenuTest.java     # видимость бургеров и переходы на страницы товаров
    ├── NutritionInfoTest.java  # соответствие данных КБЖУ выбранному товару
    └── KnownIssuesTest.java    # регресс-тесты на известные баги сайта
```

Тесты используют Page Object: логика взаимодействия со страницей вынесена в классы `pages`, тесты содержат только сценарии и проверки.

## Что покрыто

- **BurgerMenuTest** — ключевые бургеры видны в меню, клик по плитке открывает корректную страницу товара (параметризованный тест по 8 бургерам).
- **NutritionInfoTest** — модалка с КБЖУ показывает данные именно того товара, который был открыт, и содержит все ожидаемые нутриенты (Energie, Vet, Koolhydraten, Eiwitten).
- **KnownIssuesTest** — намеренно «красные» регресс-тесты, фиксирующие текущие баги продакшна (пустой `alt` у картинок бургеров в меню, невалидный SVG-атрибут `height="auto"`, вызывающий ошибки в консоли браузера). Тесты должны оставаться красными до исправления на стороне BurgerKing.

## Запуск тестов

```bash
mvn test
```

Запуск конкретного класса:

```bash
mvn -Dtest=BurgerMenuTest test
```

Тесты открывают браузер Chrome через Selenide/Selenium; для локального запуска нужен установленный Google Chrome, версия ChromeDriver подбирается автоматически (Selenium Manager).

## Allure-отчёт

```bash
mvn allure:serve
```

## Известные особенности окружения

- Если в `PATH` есть устаревший `chromedriver` (например, из Homebrew или установленный вручную), он может конфликтовать с автоматическим подбором драйвера через Selenium Manager и приводить к ошибке `SessionNotCreated`. Решение — убрать сторонний `chromedriver` из `PATH` и дать Selenium Manager скачать версию, соответствующую установленному Chrome.
