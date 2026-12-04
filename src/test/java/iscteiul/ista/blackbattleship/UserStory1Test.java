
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
 * Classe de testes da User Story 1.
 * Verifica se o jogador consegue escolher e confirmar
 * o seu nickname no Battleship.
 */
public class UserStory1Test {

    private WebDriver driver;
    private UserStory1 userStory1;

    /**
     * Inicializa o browser e abre a página do Battleship.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().setSize(
                new org.openqa.selenium.Dimension(788, 782)
        );

        driver.get("https://papergames.io/en/battleship");

        userStory1 = new UserStory1(driver);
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
     * Testa a escolha e confirmação do nickname Pedra.
     */
    @Test
    public void chooseNickname() {

        userStory1.recusarConsentimento();

        userStory1.clickPlayVsRobot();

        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );

        wait.until(d ->
                d.findElement(org.openqa.selenium.By.cssSelector(".input-xl"))
                        .isDisplayed()
        );

        userStory1.enterNickname("Pedra");
        userStory1.confirmNickname();

        boolean gameStarted = wait.until(
                d -> d.getCurrentUrl().contains("/en/r/")
        );

        assertTrue(gameStarted,
                "O nickname não foi confirmado ou a partida não foi iniciada.");
    }
}
