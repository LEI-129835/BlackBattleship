
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes da User Story 4.
 * Verifica se o jogador consegue iniciar uma partida
 * online contra um jogador aleatório.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 userStory4;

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

        userStory4 = new UserStory4(driver);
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
     * Testa o início de uma partida online contra um jogador aleatório.
     */
    @Test
    public void jogarOnline() {

        userStory4.recusarConsentimentoSeAparecer();

        userStory4.clicarJogarOnline();

        userStory4.escolherNicknameSeNecessario("Pedra");

        userStory4.esperarInicioPartida();

        assertTrue(
                driver.getCurrentUrl().contains("/en/r/"),
                "A partida online não foi iniciada."
        );
    }
}
