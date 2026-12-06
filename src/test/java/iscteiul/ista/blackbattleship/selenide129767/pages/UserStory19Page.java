package iscteiul.ista.blackbattleship.selenide129767.pages;

import io.qameta.allure.Step;

/**
 * Page Object da User Story 19: o míssil normal atinge uma só casa.
 */
public class UserStory19Page extends RobotGameSelenidePage {

    @Step("Disparar o míssil normal sobre a casa ({row},{column})")
    public void fireNormalMissile(int row, int column) {
        selectWeapon(NORMAL_MISSILE);
        shootAt(row, column);
    }
}
