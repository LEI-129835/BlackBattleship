package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/**
 * Page Object Class da User Story 17.
 * <p>
 * "Como jogador, quero escolher o tipo de tiro numa barra de armas antes de
 * disparar, para variar a minha estratégia."
 */
public class UserStory17 extends RobotGamePage {

    /**
     * Cria o Page Object.
     *
     * @param driver controlador do browser
     */
    public UserStory17(WebDriver driver) {
        super(driver);
    }

    /** Escolhe a bomba com radiação na barra de armas. */
    public void chooseRadiationBomb() {
        selectWeapon(RADIATION_BOMB);
    }

    /** Volta a escolher o míssil normal na barra de armas. */
    public void chooseNormalMissile() {
        selectWeapon(NORMAL_MISSILE);
    }
}
