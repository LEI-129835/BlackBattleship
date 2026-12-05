package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes de aceitação (JUnit 5) para a User Story 8.
 */
public class UserStory8Test {

    private WebDriver driver;
    private UserStory8 userStory8Page;

    /**
     * Inicializa o WebDriver e configura a janela do navegador.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1024, 923));
        userStory8Page = new UserStory8(driver);
    }

    /**
     * Verifica que o temporizador de turno aparece visível após o início da partida.
     *
     * @throws InterruptedException Caso a pausa de simulação humana seja interrompida.
     */
    @Test
    public void testTurnTimerIsVisible() throws InterruptedException {
        userStory8Page.openBattleshipPage();
        userStory8Page.acceptCookiesIfPresent();
        Thread.sleep(1000);

        userStory8Page.startRobotMatch();
        userStory8Page.enterNickname("Player129857");
        Thread.sleep(1500);

        assertTrue(userStory8Page.isTurnTimerPresent(),
                "O temporizador de turno deveria estar visível durante a partida.");
    }

    /**
     * Fecha o navegador após a conclusão do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}