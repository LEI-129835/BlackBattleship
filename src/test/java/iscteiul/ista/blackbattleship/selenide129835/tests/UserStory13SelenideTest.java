package iscteiul.ista.blackbattleship.selenide129835.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide129835.pages.UserStory13Page;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;

/**
 * Teste de aceitação da User Story 13 (enviar uma mensagem no chat), escrito com Selenide e relatado pelo Allure.
 */
public class UserStory13SelenideTest {

    @BeforeAll
    static void setUpAll() {
        Configuration.browser = "chrome";
        Configuration.timeout = 20000;
        Configuration.browserSize = "1920x1080";
        SelenideLogger.addListener("AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false));
    }

    @AfterAll
    static void tearDownAll() {
        SelenideLogger.removeListener("AllureSelenide");
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }

    @Test
    @DisplayName("US13: enviar uma mensagem no chat da sala")
    void userStory13() {
        UserStory13Page game = page(UserStory13Page.class);

        game.openPage();
        game.acceptCookiesIfPresent();
        game.startGameAgainstRobot("Afonso129835");
        game.sendChatMessage("Boa Sorte");

        game.messageShouldBeDisplayed("Boa Sorte");
    }
}