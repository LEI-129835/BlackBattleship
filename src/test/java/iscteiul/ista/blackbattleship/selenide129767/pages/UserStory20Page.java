package iscteiul.ista.blackbattleship.selenide129767.pages;

import io.qameta.allure.Step;

/**
 * Page Object da User Story 20: a bomba com radiação atinge uma área em cruz.
 */
public class UserStory20Page extends RobotGameSelenidePage {

    @Step("Disparar a bomba com radiação sobre a casa ({row},{column})")
    public void fireRadiationBomb(int row, int column) {
        selectWeapon(RADIATION_BOMB);
        shootAt(row, column);
    }

    /**
     * Espera até a bomba com radiação mostrar o número de unidades indicado.
     *
     * @param expected unidades esperadas
     */
    public void radiationBombCountShouldBe(int expected) {
        weaponCountShouldBe(RADIATION_BOMB, expected);
    }

    /** @return unidades restantes da bomba com radiação */
    public int radiationBombCount() {
        return weaponCount(RADIATION_BOMB);
    }
}
