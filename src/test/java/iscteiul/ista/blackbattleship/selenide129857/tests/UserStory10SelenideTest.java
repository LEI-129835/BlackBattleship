package iscteiul.ista.blackbattleship.selenide129857.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129857.pages.UserStory10Page;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação Selenide para a User Story 10.
 */
@Feature("Partida e Fim de Jogo")
@Story("US10 - Nível e recompensa no fim da partida")
public class UserStory10SelenideTest extends BaseSelenideTest {

    @Test
    @Description("Valida que a barra de progresso de nível e recompensa aparece no ecrã de fim de partida.")
    public void testLevelAndRewardDisplayed() {
        UserStory10Page page = new UserStory10Page();
        page.openBattleshipPage();
        page.acceptCookiesIfPresent();
        page.startRobotMatch();
        page.enterNickname("Player129857");
        page.verifyExperienceBarIsPresent();
    }
}