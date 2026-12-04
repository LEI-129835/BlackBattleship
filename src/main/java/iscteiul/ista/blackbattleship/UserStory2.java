package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;

import java.time.Duration;

/**
 * Classe Page Object da User Story 2.
 * Permite iniciar uma partida contra o robot,
 * tratando também o consentimento e o pedido de nickname.
 */
public class UserStory2 {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private WebElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private WebElement nicknameField;

    @FindBy(css = ".p-3 > .btn")
    private WebElement continueButton;

    /**
     * Inicializa os elementos da página e as esperas.
     *
     * @param driver controlador utilizado para aceder à página
     */
    public UserStory2(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    /**
     * Recusa o consentimento de utilização de dados,
     * caso a janela de consentimento apareça.
     */
    public void recusarConsentimento() {
        try {
            WebElement botaoRecusar = new WebDriverWait(
                    driver, Duration.ofSeconds(5)
            ).until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(., 'Do not consent')]")
            ));

            botaoRecusar.click();

        } catch (TimeoutException e) {
            // A janela de consentimento não apareceu.
        }
    }

    /**
     * Clica no botão para iniciar uma partida contra o robot.
     */
    public void clicarPlayVsRobot() {
        wait.until(ExpectedConditions.elementToBeClickable(
                playVsRobotButton
        )).click();
    }

    /**
     * Introduz e confirma o nickname, caso seja solicitado.
     *
     * @param nickname nickname escolhido pelo jogador
     */
    public void escolherNicknameSeNecessario(String nickname) {
        try {
            WebDriverWait esperaNickname = new WebDriverWait(
                    driver, Duration.ofSeconds(5)
            );

            esperaNickname.until(
                    ExpectedConditions.visibilityOf(nicknameField)
            );

            nicknameField.clear();
            nicknameField.sendKeys(nickname);

            continueButton.click();

        } catch (TimeoutException e) {
            // O site não pediu nickname, por isso não é necessário introduzi-lo.
        }
    }

    /**
     * Aguarda até que a partida seja iniciada.
     */
    public void esperarInicioPartida() {
        wait.until(d -> d.getCurrentUrl().contains("/en/r/"));
    }
}
