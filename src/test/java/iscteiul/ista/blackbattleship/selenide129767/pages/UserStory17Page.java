package iscteiul.ista.blackbattleship.selenide129767.pages;

import io.qameta.allure.Step;

/**
 * Page Object da User Story 17: escolher o tipo de tiro na barra de armas.
 */
public class UserStory17Page extends RobotGameSelenidePage {

    @Step("Escolher a bomba com radiação")
    public void chooseRadiationBomb() {
        selectWeapon(RADIATION_BOMB);
    }

    @Step("Voltar a escolher o míssil normal")
    public void chooseNormalMissile() {
        selectWeapon(NORMAL_MISSILE);
    }
}
