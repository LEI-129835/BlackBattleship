package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes da User Story 3.
 * Verifica se o jogador consegue criar uma sala privada
 * para jogar Battleship com um amigo.
 */
public class UserStory3Test {

    private WebDriver driver;
    private UserStory3 userStory3;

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

        userStory3 = new UserStory3(driver);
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
     * Testa a criação de uma sala privada para jogar com um amigo.
     */
    @Test
    public void criarSalaPrivada() {

        // Recusa o consentimento, caso apareça.
        userStory3.recusarConsentimentoSeAparecer();

        // Clica no botão para jogar com um amigo.
        userStory3.clicarJogarComAmigo();

        // Introduz o nickname apenas se o site o pedir.
        userStory3.introduzirNicknameSeNecessario("Pedra");

        // Espera que a sala privada seja criada.
        userStory3.esperarCriacaoDaSala();

        // Verifica se o endereço corresponde a uma sala.
        String endereco = userStory3.obterEnderecoDaSala();

        assertTrue(
                endereco.contains("/en/r/"),
                "A sala privada não foi criada."
        );
    }
}