package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 12: "Como jogador, quero abortar uma partida em
 * curso com a opção Abort game (e confirmar) para sair do jogo quando já não
 * quiser continuar."
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory12}.
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 page;

    /**
     * Abre o Chrome e prepara a página do jogo antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory12(driver);
    }

    /**
     * Fecha o browser depois de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Cenário: abrir o jogo, começar uma partida contra o robot, abortar a
     * partida e confirmar. No fim, o aviso de confirmação deve estar fechado.
     */
    @Test
    @DisplayName("US12: abortar uma partida em curso com Abort game")
    public void userStory12() {
        page.open();
        page.acceptCookiesIfPresent();
        page.startGameAgainstRobot("Afonso129835");
        page.waitForGameToStart();
        page.abortGame();

        assertTrue(page.isConfirmationDialogClosed(),
                "O aviso de confirmação devia fechar depois de abortar o jogo");
    }
}
