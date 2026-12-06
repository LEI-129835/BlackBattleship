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
 * Page Test Class da User Story 20.
 * <p>
 * Verifica que a bomba com radiação atinge uma área em cruz e gasta uma unidade.
 */
public class UserStory20Test {

    private WebDriver driver;
    private UserStory20 page;

    /** Abre o browser e começa uma partida contra o robot como convidado. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(550, 691));
        page = new UserStory20(driver);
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

    /** Dispara a bomba na casa (4,4) e confirma que o contador desce de 2 para 1. */
    @Test
    @DisplayName("US20 - Bomba com radiação gasta uma unidade")
    public void radiationBombUsesOneUnit() throws InterruptedException {
        assertEquals(2, page.radiationBombCount(), "No início devia haver 2 bombas com radiação.");

        page.fireRadiationBomb(4, 4);
        Thread.sleep(1500); // pausa para se ver a explosão

        assertEquals(1, page.radiationBombCount(), "Depois do tiro devia restar 1 bomba com radiação.");
    }

    /** Dispara a bomba na casa (4,4) e confirma que a casa e as 4 vizinhas são atingidas. */
    @Test
    @DisplayName("US20 - Bomba com radiação atinge a casa e as 4 vizinhas (cruz)")
    public void radiationBombHitsCross() {
        String center = page.getCellHtml(4, 4);
        String up = page.getCellHtml(3, 4);
        String down = page.getCellHtml(5, 4);
        String left = page.getCellHtml(4, 3);
        String right = page.getCellHtml(4, 5);

        page.fireRadiationBomb(4, 4);

        assertTrue(page.waitForCellToChange(4, 4, center), "A casa central (4,4) devia ser atingida.");
        assertAll(
                () -> assertTrue(page.waitForCellToChange(3, 4, up), "A casa de cima devia ser atingida."),
                () -> assertTrue(page.waitForCellToChange(5, 4, down), "A casa de baixo devia ser atingida."),
                () -> assertTrue(page.waitForCellToChange(4, 3, left), "A casa da esquerda devia ser atingida."),
                () -> assertTrue(page.waitForCellToChange(4, 5, right), "A casa da direita devia ser atingida."));
    }
}
