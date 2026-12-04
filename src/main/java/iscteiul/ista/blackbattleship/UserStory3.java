package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Classe Page Object da User Story 3.
 * Permite criar uma sala privada para jogar Battleship com um amigo.
 */
public class UserStory3 {

    private WebDriver driver;
    private WebDriverWait wait;

    private By playWithFriendButton =
            By.cssSelector(".w-100:nth-child(1) > .btn-lg .flex-grow-1");

    private By nicknameField =
            By.cssSelector(".input-xl");

    private By continueButton =
            By.cssSelector(".p-3 > .btn");

    private By doNotConsentButton =
            By.xpath("//button[contains(., 'Do not consent')]");

    private By roomUrl =
            By.cssSelector("input");

    /**
     * Inicializa a página e o tempo de espera.
     *
     * @param driver controlador do browser
     */
    public UserStory3(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    /**
     * Recusa o consentimento, caso a janela apareça.
     */
    public void recusarConsentimentoSeAparecer() {
        try {
            WebDriverWait esperaCurta =
                    new WebDriverWait(driver, Duration.ofSeconds(3));

            WebElement botao = esperaCurta.until(
                    ExpectedConditions.elementToBeClickable(doNotConsentButton)
            );

            botao.click();
        } catch (Exception e) {
            // A janela de consentimento não apareceu.
        }
    }

    /**
     * Clica no botão para jogar com um amigo.
     */
    public void clicarJogarComAmigo() {
        wait.until(ExpectedConditions.elementToBeClickable(playWithFriendButton));
        driver.findElement(playWithFriendButton).click();
    }

    /**
     * Introduz o nickname, caso o formulário seja apresentado.
     *
     * @param nickname nome escolhido pelo jogador
     */
    public void introduzirNicknameSeNecessario(String nickname) {
        try {
            WebDriverWait esperaCurta =
                    new WebDriverWait(driver, Duration.ofSeconds(5));

            WebElement campo = esperaCurta.until(
                    ExpectedConditions.visibilityOfElementLocated(nicknameField)
            );

            campo.clear();
            campo.sendKeys(nickname);

            driver.findElement(continueButton).click();

        } catch (Exception e) {
            // O nickname já está guardado e não foi pedido novamente.
        }
    }

    /**
     * Espera que a sala privada seja criada.
     */
    public void esperarCriacaoDaSala() {
        wait.until(d -> d.getCurrentUrl().contains("/en/r/"));
    }

    /**
     * Obtém o endereço da sala privada.
     *
     * @return endereço atual da sala
     */
    public String obterEnderecoDaSala() {
        return driver.getCurrentUrl();
    }
}