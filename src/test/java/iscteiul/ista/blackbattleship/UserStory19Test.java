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
 * Page Test Class da User Story 19.
 * <p>
 * Verifica que o míssil normal atinge apenas uma casa do tabuleiro do adversário.
 */
public class UserStory19Test {

    private WebDriver driver;
    private UserStory19 page;

    /** Abre o browser e começa uma partida contra o robot como convidado. */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(550, 691));
        page = new UserStory19(driver);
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

    /** Dispara o míssil normal na casa (3,3) e confirma que só essa casa muda. */
    @Test
    @DisplayName("US19 - Míssil normal atinge apenas a casa escolhida")
    public void normalMissileHitsOneCell() {
        String target = page.getCellHtml(3, 3);
        String up = page.getCellHtml(2, 3);
        String down = page.getCellHtml(4, 3);
        String left = page.getCellHtml(3, 2);
        String right = page.getCellHtml(3, 4);

        page.fireNormalMissile(3, 3);

        assertTrue(page.waitForCellToChange(3, 3, target), "A casa (3,3) devia ficar marcada pelo tiro.");
        assertAll(
                () -> assertEquals(up, page.getCellHtml(2, 3), "A casa de cima não devia ser atingida."),
                () -> assertEquals(down, page.getCellHtml(4, 3), "A casa de baixo não devia ser atingida."),
                () -> assertEquals(left, page.getCellHtml(3, 2), "A casa da esquerda não devia ser atingida."),
                () -> assertEquals(right, page.getCellHtml(3, 4), "A casa da direita não devia ser atingida."));
    }
}
