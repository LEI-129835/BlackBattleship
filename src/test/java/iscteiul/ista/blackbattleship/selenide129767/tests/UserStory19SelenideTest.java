package iscteiul.ista.blackbattleship.selenide129767.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129767.pages.UserStory19Page;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;

/**
 * Teste de aceitação da User Story 19 ("Como jogador, quero que o míssil normal
 * atinja uma só casa do tabuleiro adversário").
 */
@Feature("Armas")
public class UserStory19SelenideTest extends BaseSelenideTest {

    @Test
    @Story("US19")
    @DisplayName("US19: o míssil normal atinge apenas a casa escolhida")
    void normalMissileHitsOneCell() {
        UserStory19Page game = page(UserStory19Page.class);
        game.openPage();
        game.startGameVsRobot(NICKNAME);

        String target = game.cellHtml(3, 3);
        String up = game.cellHtml(2, 3);
        String down = game.cellHtml(4, 3);
        String left = game.cellHtml(3, 2);
        String right = game.cellHtml(3, 4);

        game.fireNormalMissile(3, 3);

        game.cellShouldBeHit(3, 3, target);
        game.cellShouldNotBeHit(2, 3, up);
        game.cellShouldNotBeHit(4, 3, down);
        game.cellShouldNotBeHit(3, 2, left);
        game.cellShouldNotBeHit(3, 4, right);
    }
}
