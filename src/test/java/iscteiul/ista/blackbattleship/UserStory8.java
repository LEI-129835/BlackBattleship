package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 8:
 * Verificar se o temporizador de turno é apresentado ao jogador durante a partida.
 */
public class UserStory8 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Localizadores CSS/XPath
    private final By consentCookiesButton = By.cssSelector(".fc-cta-consent, button[aria-label='Consent'], button[aria-label='Autorizar']");
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInput = By.cssSelector("ngb-modal-window input, .modal input, input[type='text']");
    private final By nicknameContinueButton = By.xpath("//ngb-modal-window//app-juicy-button//button | //div[contains(@class,'modal')]//app-juicy-button//button | //button[contains(normalize-space(.), 'Continue')]");
    private final By turnTimerElement = By.cssSelector("app-timer, .text-white > .ng-star-inserted > span:nth-child(1)");

    /**
     * Construtor da classe Page Object UserStory8.
     *
     * @param driver Instância ativa do WebDriver.
     */
    public UserStory8(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Acede diretamente à página do jogo Battleship na plataforma Papergames.
     */
    public void openBattleshipPage() {
        driver.get("https://papergames.io/en/battleship");
    }

    /**
     * Aceita o modal de consentimento de cookies (GDPR), caso seja apresentado.
     */
    public void acceptCookiesIfPresent() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(4));
            WebElement consentBtn = shortWait.until(ExpectedConditions.elementToBeClickable(consentCookiesButton));
            consentBtn.click();
        } catch (Exception ignored) {
            // O modal de cookies não apareceu
        }
    }

    /**
     * Inicia uma nova partida contra o robot.
     */
    public void startRobotMatch() {
        WebElement robotBtn = wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton));
        robotBtn.click();
    }

    /**
     * Introduz um nickname e clica em Continue no modal de identificação.
     *
     * @param nickname Nome de jogador a utilizar.
     */
    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(nicknameInput));
        input.click();
        input.clear();
        input.sendKeys(nickname);

        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(nicknameContinueButton));
        continueBtn.click();
    }

    /**
     * Verifica se o temporizador de jogada está presente e visível no ecrã.
     *
     * @return {@code true} se o temporizador estiver visível; {@code false} caso contrário.
     */
    public boolean isTurnTimerPresent() {
        WebElement timer = wait.until(ExpectedConditions.visibilityOfElementLocated(turnTimerElement));
        return timer.isDisplayed();
    }
}