package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 10:
 * Verificar a apresentação do nível e da barra de progresso/recompensa no fim da partida.
 */
public class UserStory10 {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final WebDriverWait matchEndWait;

    // Localizadores CSS/XPath
    private final By consentCookiesButton = By.cssSelector(".fc-cta-consent, button[aria-label='Consent'], button[aria-label='Autorizar']");
    private final By playVsRobotButton = By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");
    private final By nicknameInput = By.cssSelector("ngb-modal-window input, .modal input, input[type='text']");
    private final By nicknameContinueButton = By.xpath("//ngb-modal-window//app-juicy-button//button | //div[contains(@class,'modal')]//app-juicy-button//button | //button[contains(normalize-space(.), 'Continue')]");
    private final By experienceProgressBar = By.cssSelector("app-experience-meter .progress-bar, .progress-bar");

    /**
     * Construtor da classe Page Object UserStory10.
     *
     * @param driver Instância ativa do WebDriver.
     */
    public UserStory10(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Espera prolongada (60s) para o turno expirar por timeout e surgir o ecrã de recompensas
        this.matchEndWait = new WebDriverWait(driver, Duration.ofSeconds(60));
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
     * Inicia uma partida contra o robot.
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
     * Aguarda pelo término da partida e verifica se a barra de progresso de nível e recompensa está visível.
     *
     * @return {@code true} se a barra de experiência estiver visível; {@code false} caso contrário.
     */
    public boolean isExperienceBarPresent() {
        WebElement progressBar = matchEndWait.until(ExpectedConditions.visibilityOfElementLocated(experienceProgressBar));
        return progressBar.isDisplayed();
    }
}