package iscteiul.ista.blackbattleship.selenide129767.pages;

/**
 * Page Object da User Story 18: ver quantas unidades restam de cada arma especial.
 */
public class UserStory18Page extends RobotGameSelenidePage {

    /** @return unidades restantes da explosão em cogumelo */
    public int mushroomCount() {
        return weaponCount(MUSHROOM);
    }

    /** @return unidades restantes da salva de mísseis */
    public int missileSalvoCount() {
        return weaponCount(MISSILE_SALVO);
    }

    /** @return unidades restantes da bomba com radiação */
    public int radiationBombCount() {
        return weaponCount(RADIATION_BOMB);
    }
}
