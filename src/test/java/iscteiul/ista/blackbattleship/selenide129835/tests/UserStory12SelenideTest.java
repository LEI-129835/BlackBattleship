package iscteiul.ista.blackbattleship.selenide129835.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.selenide129835.pages.UserStory12Page;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.closeWebDriver;
import static com.codeborne.selenide.Selenide.page;

/**
 * Teste de aceitação da User Story 12 ("Como jogador, quero abortar uma partida
 * em curso com a opção Abort game (e confirmar)"), escrito com Selenide e
 * relatado pelo Allure.
 */
public class UserStory12SelenideTest {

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
    @DisplayName("US12: abortar uma partida em curso com Abort game")
    void userStory12() {
        UserStory12Page game = page(UserStory12Page.class);

        game.openPage();
        game.acceptCookiesIfPresent();
        game.startGameAgainstRobot("Afonso129835");
        game.waitForGameToStart();
        game.abortGame();

        game.confirmationDialogShouldBeClosed();
    }
}