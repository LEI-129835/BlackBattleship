package iscteiul.ista.blackbattleship.selenide129857.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129857.pages.UserStory8Page;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação Selenide para a User Story 8.
 */
@Feature("Partida e Fim de Jogo")
@Story("US8 - Temporizador de turno")
public class UserStory8SelenideTest extends BaseSelenideTest {

    @Test
    @Description("Valida que o temporizador de jogada está visível durante a partida.")
    public void testTurnTimerIsVisible() {
        UserStory8Page page = new UserStory8Page();
        page.openBattleshipPage();
        page.acceptCookiesIfPresent();
        page.startRobotMatch();
        page.enterNickname("Player129857");
        page.verifyTurnTimerIsVisible();
    }
}