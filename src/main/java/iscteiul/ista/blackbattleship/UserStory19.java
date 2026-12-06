package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/**
 * Page Object Class da User Story 19.
 * <p>
 * "Como jogador, quero que o míssil normal atinja uma só casa do tabuleiro
 * adversário."
 */
public class UserStory19 extends RobotGamePage {

    /**
     * Cria o Page Object.
     *
     * @param driver controlador do browser
     */
    public UserStory19(WebDriver driver) {
        super(driver);
    }

    /**
     * Dispara o míssil normal sobre uma casa.
     *
     * @param row    linha (0 a 9)
     * @param column coluna (0 a 9)
     */
    public void fireNormalMissile(int row, int column) {
        selectWeapon(NORMAL_MISSILE);
        shootAt(row, column);
    }
}
