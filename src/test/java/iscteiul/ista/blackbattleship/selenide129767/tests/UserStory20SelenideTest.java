package iscteiul.ista.blackbattleship.selenide129767.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129767.pages.UserStory20Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da User Story 20 ("Como jogador, quero que a bomba com
 * radiação atinja uma área em cruz: a casa escolhida e as 4 vizinhas").
 */
@Feature("Armas")
public class UserStory20SelenideTest extends BaseSelenideTest {

    private UserStory20Page game;

    @BeforeEach
    void startGame() {
        game = page(UserStory20Page.class);
        game.openPage();
        game.startGameVsRobot(NICKNAME);
    }

    @Test
    @Story("US20")
    @DisplayName("US20: a bomba com radiação gasta uma unidade")
    void radiationBombUsesOneUnit() {
        assertEquals(2, game.radiationBombCount(), "No início devia haver 2 bombas com radiação.");
        String center = game.cellHtml(4, 4);

        game.fireRadiationBomb(4, 4);
        game.cellShouldBeHit(4, 4, center);

        game.radiationBombCountShouldBe(1);
    }

    @Test
    @Story("US20")
    @DisplayName("US20: a bomba com radiação atinge a casa e as 4 vizinhas (cruz)")
    void radiationBombHitsCross() {
        String center = game.cellHtml(4, 4);
        String up = game.cellHtml(3, 4);
        String down = game.cellHtml(5, 4);
        String left = game.cellHtml(4, 3);
        String right = game.cellHtml(4, 5);

        game.fireRadiationBomb(4, 4);

        game.cellShouldBeHit(4, 4, center);
        game.cellShouldBeHit(3, 4, up);
        game.cellShouldBeHit(5, 4, down);
        game.cellShouldBeHit(4, 3, left);
        game.cellShouldBeHit(4, 5, right);
    }
}
