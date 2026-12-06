package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/**
 * Page Object Class da User Story 18.
 * <p>
 * "Como jogador, quero ver quantas unidades me restam de cada arma especial,
 * para saber quais posso usar."
 */
public class UserStory18 extends RobotGamePage {

    /**
     * Cria o Page Object.
     *
     * @param driver controlador do browser
     */
    public UserStory18(WebDriver driver) {
        super(driver);
    }

    /** @return unidades restantes da explosão em cogumelo */
    public int mushroomCount() {
        return getWeaponCount(MUSHROOM);
    }

    /** @return unidades restantes da salva de mísseis */
    public int missileSalvoCount() {
        return getWeaponCount(MISSILE_SALVO);
    }

    /** @return unidades restantes da bomba com radiação */
    public int radiationBombCount() {
        return getWeaponCount(RADIATION_BOMB);
    }
}
