package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class da User Story 17.
 * <p>
 * Verifica que o jogador consegue escolher o tipo de tiro na barra de armas.
 */
public class UserStory17Test {

    private WebDriver driver;
    private UserStory17 page;

    /** Abre o browser e começa uma partida contra o robot como convidado. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(550, 691));
        page = new UserStory17(driver);
        page.open();
        page.startGameVsRobot("Tester129767");
    }

    /** Fecha o browser no fim de cada teste. */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /** Escolhe a bomba com radiação e confirma que passa a ser a arma selecionada. */
    @Test
    @DisplayName("US17 - Escolher a bomba com radiação na barra de armas")
    public void chooseRadiationBomb() throws InterruptedException {
        assertTrue(page.isWeaponSelected(RobotGamePage.NORMAL_MISSILE),
                "No início da partida o míssil normal devia estar selecionado.");

        page.chooseRadiationBomb();
        Thread.sleep(1000); // pausa para se ver a seleção

        assertTrue(page.isWeaponSelected(RobotGamePage.RADIATION_BOMB),
                "A bomba com radiação devia ficar selecionada.");
        assertFalse(page.isWeaponSelected(RobotGamePage.NORMAL_MISSILE),
                "O míssil normal deixou de estar selecionado.");
    }

    /** Escolhe a bomba e depois volta ao míssil normal. */
    @Test
    @DisplayName("US17 - Voltar a escolher o míssil normal depois da bomba")
    public void switchBackToNormalMissile() throws InterruptedException {
        page.chooseRadiationBomb();
        Thread.sleep(500);
        page.chooseNormalMissile();
        Thread.sleep(500);

        assertTrue(page.isWeaponSelected(RobotGamePage.NORMAL_MISSILE),
                "O míssil normal devia voltar a ficar selecionado.");
        assertFalse(page.isWeaponSelected(RobotGamePage.RADIATION_BOMB),
                "A bomba com radiação devia deixar de estar selecionada.");
    }
}
