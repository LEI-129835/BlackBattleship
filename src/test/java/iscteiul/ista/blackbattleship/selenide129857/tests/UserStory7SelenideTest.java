package iscteiul.ista.blackbattleship.selenide129857.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129857.pages.UserStory7Page;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação Selenide para a User Story 7.
 */
@Feature("Partida e Fim de Jogo")
@Story("US7 - Feedback visual de disparo (água ou navio)")
public class UserStory7SelenideTest extends BaseSelenideTest {

    @Test
    @Description("Valida que ao clicar numa célula do tabuleiro adversário é exibido o feedback visual do disparo.")
    public void testShotFeedbackDisplayed() {
        UserStory7Page page = new UserStory7Page();
        page.openBattleshipPage();
        page.acceptCookiesIfPresent();
        page.startRobotMatch();
        page.enterNickname("Player129857");
        page.fireShotAtOpponentBoard();
        page.verifyShotFeedbackDisplayed();
    }
}