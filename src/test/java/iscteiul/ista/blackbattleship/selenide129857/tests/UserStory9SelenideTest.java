package iscteiul.ista.blackbattleship.selenide129857.tests;

import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129857.pages.UserStory9Page;
import org.junit.jupiter.api.Test;

/**
 * Teste de aceitação Selenide para a User Story 9.
 */
@Feature("Partida e Fim de Jogo")
@Story("US9 - Apresentação do vencedor e resultado final")
public class UserStory9SelenideTest extends BaseSelenideTest {

    @Test
    @Description("Valida que o painel de resultado e vencedor é apresentado após o fim da partida.")
    public void testMatchResultIsDisplayed() {
        UserStory9Page page = new UserStory9Page();
        page.openBattleshipPage();
        page.acceptCookiesIfPresent();
        page.startRobotMatch();
        page.enterNickname("Player129857");
        page.verifyMatchResultIsDisplayed();
    }
}