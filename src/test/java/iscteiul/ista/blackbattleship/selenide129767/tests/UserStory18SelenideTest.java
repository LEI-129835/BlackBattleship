package iscteiul.ista.blackbattleship.selenide129767.tests;

import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import iscteiul.ista.blackbattleship.selenide129767.pages.UserStory18Page;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.page;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste de aceitação da User Story 18 ("Como jogador, quero ver quantas unidades
 * me restam de cada arma especial").
 */
@Feature("Armas")
public class UserStory18SelenideTest extends BaseSelenideTest {

    @Test
    @Story("US18")
    @DisplayName("US18: unidades das armas especiais no início da partida")
    void initialWeaponCounts() {
        UserStory18Page game = page(UserStory18Page.class);
        game.openPage();
        game.startGameVsRobot(NICKNAME);

        assertAll(
                () -> assertEquals(0, game.mushroomCount(), "Explosão em cogumelo devia ter 0 unidades."),
                () -> assertEquals(0, game.missileSalvoCount(), "Salva de mísseis devia ter 0 unidades."),
                () -> assertEquals(2, game.radiationBombCount(), "Bomba com radiação devia ter 2 unidades."));
    }
}
