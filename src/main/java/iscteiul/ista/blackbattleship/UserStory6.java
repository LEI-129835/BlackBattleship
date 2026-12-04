
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

/**
 * Classe Page Object da User Story 6.
 * Permite iniciar uma partida contra o robot
 * e disparar numa posição do tabuleiro adversário.
 */
public class UserStory6 {

    private WebDriver driver;
    private WebDriverWait wait;

    private By playVsRobotButton =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    private By nicknameField =
            By.cssSelector(".input-xl");

    private By continueButton =
            By.cssSelector(".p-3 > .btn");

    private By consentButton =
            By.xpath("//button[contains(., 'Do not consent')]");

    private By opponentBoardPosition =
            By.cssSelector(".hover");

    /**
     * Inicializa a página e o tempo de espera.
     *
     * @param driver controlador utilizado para aceder à página
     */
    public UserStory6(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /**
     * Recusa o consentimento, caso a janela apareça.
     */
    public void recusarConsentimentoSeAparecer() {
        try {
            WebElement botao = new WebDriverWait(
                    driver, Duration.ofSeconds(5)
            ).until(ExpectedConditions.elementToBeClickable(consentButton));

            botao.click();

        } catch (TimeoutException e) {
            // A janela de consentimento não apareceu.
        }
    }

    /**
     * Inicia uma partida contra o robot.
     */
    public void iniciarPartidaContraRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(playVsRobotButton))
                .click();
    }

    /**
     * Introduz e confirma o nickname, caso seja solicitado.
     *
     * @param nickname nome escolhido pelo jogador
     */
    public void escolherNicknameSeNecessario(String nickname) {
        try {
            WebDriverWait esperaNickname =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            WebElement campo = esperaNickname.until(
                    ExpectedConditions.visibilityOfElementLocated(nicknameField)
            );

            campo.clear();
            campo.sendKeys(nickname);

            wait.until(ExpectedConditions.elementToBeClickable(continueButton))
                    .click();

        } catch (TimeoutException e) {
            // O site não pediu nickname.
        }
    }

    /**
     * Aguarda que o tabuleiro adversário esteja disponível.
     */
    public void esperarTabuleiroAdversario() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                opponentBoardPosition
        ));
    }

    /**
     * Dispara numa posição disponível do tabuleiro adversário.
     */
    public void disparar() {
        wait.until(ExpectedConditions.elementToBeClickable(
                opponentBoardPosition
        )).click();
    }
}
