package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 15: criar um torneio.
 * <p>
 * Esta classe concentra as operações sobre a página inicial do jogo Battleship
 * Online e sobre a página de criação de torneios, com os respetivos localizadores.
 * A lógica de teste (JUnit) fica na classe {@code UserStory15Test}, de modo que uma
 * alteração na página só obrigue a mudar esta classe.
 */
public class UserStory15 {

    /** Endereço da página inicial do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera por elementos que dependem do carregamento da página. */
    private static final Duration PAGE_TIMEOUT = Duration.ofSeconds(20);

    /** Tempo máximo de espera por elementos que podem não aparecer (cookies). */
    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);

    private static final By COOKIE_CONSENT_BUTTON = By.cssSelector(".fc-cta-consent > .fc-button-label");
    private static final By CREATE_TOURNAMENT_BUTTON =
            By.xpath("//span[contains(@class,'front') and contains(.,'Create tournament')]");
    private static final By TOURNAMENT_CREATION_TITLE =
            By.xpath("//*[normalize-space(text())='Tournament creation']");

    private final WebDriver driver;

    /**
     * Cria a Page Object Class associada a um browser já iniciado.
     *
     * @param driver o WebDriver usado para controlar o browser
     */
    public UserStory15(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Abre a página inicial do jogo.
     */
    public void open() {
        driver.get(URL);
    }

    /**
     * Aceita o aviso de cookies, caso apareça. Se não aparecer dentro do tempo
     * de espera curto, não faz nada.
     */
    public void acceptCookiesIfPresent() {
        try {
            new WebDriverWait(driver, SHORT_TIMEOUT)
                    .until(ExpectedConditions.elementToBeClickable(COOKIE_CONSENT_BUTTON))
                    .click();
        } catch (TimeoutException e) {
            // o aviso de cookies não apareceu (já foi aceite anteriormente)
        }
    }

    /**
     * Clica no botão "Create tournament" da página inicial.
     */
    public void clickCreateTournament() {
        new WebDriverWait(driver, PAGE_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(CREATE_TOURNAMENT_BUTTON))
                .click();
    }

    /**
     * Indica se a página de criação de torneios está aberta, ou seja, se o título
     * "Tournament creation" ficou visível.
     *
     * @return {@code true} se o título ficou visível dentro do tempo de espera
     */
    public boolean isTournamentCreationPageOpen() {
        try {
            new WebDriverWait(driver, PAGE_TIMEOUT)
                    .until(ExpectedConditions.visibilityOfElementLocated(TOURNAMENT_CREATION_TITLE));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}
