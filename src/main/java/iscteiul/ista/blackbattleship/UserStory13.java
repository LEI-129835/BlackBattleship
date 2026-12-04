package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class da User Story 13: enviar uma mensagem no chat da sala.
 * <p>
 * Esta classe concentra as operações sobre a página do jogo Battleship Online
 * e os respetivos localizadores CSS e XPath. A lógica de teste (JUnit) fica na
 * classe {@code UserStory13Test}, de modo que uma alteração na página só obrigue
 * a mudar esta classe.
 */
public class UserStory13 {

    /** Endereço da página inicial do jogo. */
    public static final String URL = "https://papergames.io/en/battleship";

    /** Tempo máximo de espera por elementos que dependem do carregamento do jogo. */
    private static final Duration GAME_TIMEOUT = Duration.ofSeconds(20);

    /** Tempo máximo de espera por elementos que podem não aparecer (cookies, nickname). */
    private static final Duration SHORT_TIMEOUT = Duration.ofSeconds(5);

    private static final By COOKIE_CONSENT_BUTTON = By.cssSelector(".fc-cta-consent > .fc-button-label");
    private static final By PLAY_VS_ROBOT_BUTTON = By.xpath("//span[contains(.,'Play vs robot')]");
    private static final By NICKNAME_INPUT = By.cssSelector(".input-xl");
    private static final By CHAT_INPUT = By.xpath("//form[.//textarea]//textarea");
    private static final By CHAT_SEND_BUTTON = By.xpath("//form[.//textarea]/button");

    private final WebDriver driver;

    /**
     * Cria a Page Object Class associada a um browser já iniciado.
     *
     * @param driver o WebDriver usado para controlar o browser
     */
    public UserStory13(WebDriver driver) {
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
     * Escreve uma mensagem na caixa do chat e envia-a com o botão de enviar.
     *
     * @param message o texto da mensagem
     */
    public void sendChatMessage(String message) {
        WebDriverWait wait = new WebDriverWait(driver, GAME_TIMEOUT);
        wait.until(ExpectedConditions.elementToBeClickable(CHAT_INPUT)).sendKeys(message);
        wait.until(ExpectedConditions.elementToBeClickable(CHAT_SEND_BUTTON)).click();
    }

    /**
     * Indica se uma mensagem aparece no painel do chat.
     *
     * @param message o texto da mensagem a procurar
     * @return {@code true} se o texto ficou visível dentro do tempo de espera
     */
    public boolean isMessageDisplayed(String message) {
        By messageLocator = By.xpath("//*[normalize-space(text())='" + message + "']");
        try {
            new WebDriverWait(driver, SHORT_TIMEOUT)
                    .until(ExpectedConditions.visibilityOfElementLocated(messageLocator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}