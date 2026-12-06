package iscteiul.ista.blackbattleship.selenide129857.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129857.pages.UserStory11Page;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação Selenide para a User Story 11.
 */
@Feature("Partida e Fim de Jogo")
@Story("US11 - Voltar a jogar (Play again)")
public class UserStory11SelenideTest extends BaseSelenideTest {

    @Test
    @Description("Valida que ao clicar em 'Play again' no fim da partida é iniciado um novo tabuleiro de jogo.")
    public void testPlayAgainStartsNewMatch() {
        UserStory11Page page = new UserStory11Page();
        page.openBattleshipPage();
        page.acceptCookiesIfPresent();
        page.startRobotMatch();
        page.enterNickname("Player129857");
        page.clickPlayAgainAfterMatchEnds();
        page.verifyNewMatchBoardReady();
    }
}