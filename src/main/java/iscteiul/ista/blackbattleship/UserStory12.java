package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 12: abortar uma partida em curso.
 * <p>
 * Esta classe concentra as operações sobre a página do jogo Battleship Online
 * (https://papergames.io/en/battleship) e os respetivos localizadores CSS e XPath.
 * A lógica de teste (JUnit) fica na classe {@code UserStory12Test}, de modo que uma
 * alteração na página só obrigue a mudar esta classe.
 */
public class UserStory12 {

    /** Endereço da página inicial do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera por elementos que dependem do carregamento do jogo. */
    private static final Duration GAME_TIMEOUT = Duration.ofSeconds(20);

    /** Tempo máximo de espera por elementos que podem não aparecer (cookies, nickname). */
    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);

    private static final By COOKIE_CONSENT_BUTTON = By.cssSelector(".fc-cta-consent > .fc-button-label");
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//span[contains(.,'Play vs robot')]");
    private static final By NICKNAME_INPUT = By.cssSelector(".input-xl");
    private static final By ABORT_GAME_BUTTON = By.xpath("//button[contains(.,'Abort game')]");
    private static final By CONFIRM_ABORT_BUTTON = By.cssSelector(".btn-danger");
    private static final By CONFIRM_DIALOG = By.cssSelector("mat-dialog-container");

    private final WebDriver driver;

    /**
     * Cria a Page Object Class associada a um browser já iniciado.
     *
     * @param driver o WebDriver usado para controlar o browser
     */
    public UserStory12(WebDriver driver) {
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
     * Inicia uma partida contra o robot. Se o site pedir um nickname (primeira
     * utilização), escreve-o e confirma com Enter.
     *
     * @param nickname o nickname a usar, se for pedido
     */
    public void startGameAgainstRobot(String nickname) {
        new WebDriverWait(driver, GAME_TIMEOUT)
                .until(ExpectedConditions.elementToBeClickable(PLAY_VS_ROBOT_BUTTON))
                .click();
        try {
            new WebDriverWait(driver, SHORT_TIMEOUT)
                    .until(ExpectedConditions.visibilityOfElementLocated(NICKNAME_INPUT))
                    .sendKeys(nickname, Keys.ENTER);
        } catch (TimeoutException e) {
            // o site já conhece o nickname, a partida começa logo
        }
    }

    /**
     * Espera até a partida estar a decorrer, ou seja, até o botão "Abort game"
     * ficar visível.
     */
    public void waitForGameToStart() {
        new WebDriverWait(driver, GAME_TIMEOUT)
                .until(ExpectedConditions.visibilityOfElementLocated(ABORT_GAME_BUTTON));
    }

    /**
     * Aborta a partida em curso: clica em "Abort game" e confirma no aviso
     * "Are you sure you want to continue?".
     */
    public void abortGame() {
        WebDriverWait wait = new WebDriverWait(driver, GAME_TIMEOUT);
        wait.until(ExpectedConditions.elementToBeClickable(ABORT_GAME_BUTTON)).click();
        wait.until(ExpectedConditions.elementToBeClickable(CONFIRM_ABORT_BUTTON)).click();
    }

    /**
     * Indica se o aviso de confirmação já foi fechado depois de abortar o jogo.
     *
     * @return {@code true} se o aviso deixou de estar visível dentro do tempo de espera
     */
    public boolean isConfirmationDialogClosed() {
        try {
            return new WebDriverWait(driver, SHORT_TIMEOUT)
                    .until(ExpectedConditions.invisibilityOfElementLocated(CONFIRM_DIALOG));
        } catch (TimeoutException e) {
            return false;
        }
    }
}