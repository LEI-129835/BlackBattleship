package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 14: consultar o ranking dos melhores jogadores.
 * <p>
 * Esta classe concentra as operações sobre a página inicial do jogo Battleship
 * Online e os respetivos localizadores. A lógica de teste (JUnit) fica na classe
 * {@code UserStory14Test}, de modo que uma alteração na página só obrigue a mudar
 * esta classe.
 */
public class UserStory14 {

    /** Endereço da página inicial do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Parte do endereço da página do ranking (torneio diário), aberta por "See all". */
    public static final String RANKING_URL_PART = "/en/t/";

    /** Tempo máximo de espera por elementos que dependem do carregamento da página. */
    private static final Duration PAGE_TIMEOUT = Duration.ofSeconds(20);

    /** Tempo máximo de espera por elementos que podem não aparecer (cookies). */
    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);

    private static final By COOKIE_CONSENT_BUTTON = By.cssSelector(".fc-cta-consent > .fc-button-label");
    private static final By SEE_ALL_LINK = By.linkText("See all");

    private final WebDriver driver;

    /**
     * Cria a Page Object Class associada a um browser já iniciado.
     *
     * @param driver o WebDriver usado para controlar o browser
     */
    public UserStory14(WebDriver driver) {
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
     * Clica em "See all", por baixo do ranking, para ver o ranking completo.
     */
    public void clickSeeAll() {
        new WebDriverWait(driver, PAGE_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(SEE_ALL_LINK))
                .click();
    }

    /**
     * Indica se a página do ranking foi aberta, ou seja, se o endereço do
     * browser passou a conter {@link #RANKING_URL_PART}.
     *
     * @return {@code true} se a página do ranking abriu dentro do tempo de espera
     */
    public boolean isRankingPageOpen() {
        try {
            return new WebDriverWait(driver, PAGE_TIMEOUT)
                    .until(ExpectedConditions.urlContains(RANKING_URL_PART));
        } catch (TimeoutException e) {
            return false;
        }
    }
}
