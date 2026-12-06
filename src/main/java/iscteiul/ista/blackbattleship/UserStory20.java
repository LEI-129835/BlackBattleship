package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/**
 * Page Object Class da User Story 20.
 * <p>
 * "Como jogador, quero que a bomba com radiação atinja uma área em cruz (a casa
 * escolhida e as 4 vizinhas), para acertar em várias posições com um só tiro."
 */
public class UserStory20 extends RobotGamePage {

    /**
     * Cria o Page Object.
     *
     * @param driver controlador do browser
     */
    public UserStory20(WebDriver driver) {
        super(driver);
    }

    /**
     * Dispara a bomba com radiação sobre uma casa.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void fireRadiationBomb(int row, int column) {
        selectWeapon(RADIATION_BOMB);
        shootAt(row, column);
    }

    /** @return unidades restantes da bomba com radiação */
    public int radiationBombCount() {
        return getWeaponCount(RADIATION_BOMB);
    }
}
