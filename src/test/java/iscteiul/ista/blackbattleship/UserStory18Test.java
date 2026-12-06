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
 * Page Test Class da User Story 18.
 * <p>
 * Verifica que a barra de armas mostra as unidades restantes de cada arma especial.
 */
public class UserStory18Test {

    private WebDriver driver;
    private UserStory18 page;

    /** Abre o browser e começa uma partida contra o robot como convidado. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(550, 691));
        page = new UserStory18(driver);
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

    /** Confirma as unidades de cada arma especial no início da partida. */
    @Test
    @DisplayName("US18 - Unidades das armas especiais no início da partida")
    public void initialWeaponCounts() {
        assertAll(
                () -> assertEquals(0, page.mushroomCount(), "Explosão em cogumelo devia ter 0 unidades."),
                () -> assertEquals(0, page.missileSalvoCount(), "Salva de mísseis devia ter 0 unidades."),
                () -> assertEquals(2, page.radiationBombCount(), "Bomba com radiação devia ter 2 unidades."));
    }
}
