package iscteiul.ista.blackbattleship.selenide129767.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129767.pages.UserStory17Page;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static iscteiul.ista.blackbattleship.selenide129767.pages.RobotGameSelenidePage.NORMAL_MISSILE;
import static iscteiul.ista.blackbattleship.selenide129767.pages.RobotGameSelenidePage.RADIATION_BOMB;

/**
 * Teste de aceitação da User Story 17 ("Como jogador, quero escolher o tipo de
 * tiro numa barra de armas antes de disparar").
 */
@Feature("Armas")
public class UserStory17SelenideTest extends BaseSelenideTest {

    private UserStory17Page game;

    @BeforeEach
    void startGame() {
        game = page(UserStory17Page.class);
        game.openPage();
        game.startGameVsRobot(NICKNAME);
    }

    @Test
    @Story("US17")
    @DisplayName("US17: escolher a bomba com radiação na barra de armas")
    void chooseRadiationBomb() {
        game.weaponShouldBeSelected(NORMAL_MISSILE);
        game.chooseRadiationBomb();
        game.weaponShouldBeSelected(RADIATION_BOMB);
        game.weaponShouldNotBeSelected(NORMAL_MISSILE);
    }

    @Test
    @Story("US17")
    @DisplayName("US17: voltar a escolher o míssil normal depois da bomba")
    void switchBackToNormalMissile() {
        game.chooseRadiationBomb();
        game.chooseNormalMissile();
        game.weaponShouldBeSelected(NORMAL_MISSILE);
        game.weaponShouldNotBeSelected(RADIATION_BOMB);
    }
}
