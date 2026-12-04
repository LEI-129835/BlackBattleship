package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class da User Story 15: "Como organizador, quero criar um torneio
 * (Create tournament) para competir com vários jogadores."
 * <p>
 * Usa os métodos da Page Object Class {@link UserStory15}.
 */
public class UserStory15Test {

    private WebDriver driver;
    private UserStory15 page;

    /**
     * Abre o Chrome e prepara a página do jogo antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        page = new UserStory15(driver);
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
     * Cenário: abrir o jogo e clicar em "Create tournament". No fim, deve estar
     * aberta a página "Tournament creation".
     */
    @Test
    @DisplayName("US15: abrir a página de criação de torneios")
    public void userStory15() {
        page.open();
        page.acceptCookiesIfPresent();
        page.clickCreateTournament();

        assertTrue(page.isTournamentCreationPageOpen(),
                "A página Tournament creation devia ter ficado visível");
    }
}