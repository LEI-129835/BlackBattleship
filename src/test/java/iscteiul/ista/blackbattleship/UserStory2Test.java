
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes da User Story 2.
 * Verifica se o jogador consegue iniciar uma partida
 * contra o robot no Battleship.
 */
public class UserStory2Test {

    private WebDriver driver;
    private UserStory2 userStory2;

    /**
     * Inicializa o browser e abre a página do Battleship.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().setSize(
                new org.openqa.selenium.Dimension(816, 816)
        );

        driver.get("https://papergames.io/en/battleship");

        userStory2 = new UserStory2(driver);
    }

    /**
     * Fecha o browser depois da execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa o início de uma partida contra o robot.
     */
    @Test
    public void playAgainstRobot() {

        userStory2.recusarConsentimento();

        userStory2.clicarPlayVsRobot();

        userStory2.escolherNicknameSeNecessario("Pedra");

        userStory2.esperarInicioPartida();

        assertTrue(
                driver.getCurrentUrl().contains("/en/r/"),
                "A partida contra o robot não foi iniciada."
        );
    }
}
