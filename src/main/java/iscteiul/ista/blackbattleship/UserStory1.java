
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
 * Classe Page Object da User Story 1.
 * Representa a página do Battleship e permite escolher
 * e confirmar o nickname do jogador.
 */
public class UserStory1 {

    private WebDriver driver;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private WebElement playVsRobotButton;

    @FindBy(css = ".input-xl")
    private WebElement nicknameField;

    @FindBy(css = ".p-3 > .btn")
    private WebElement continueButton;

    /**
     * Inicializa os elementos da página.
     *
     * @param driver controlador utilizado para aceder à página
     */
    public UserStory1(WebDriver driver) {
        this.driver = driver;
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
    public void clickPlayVsRobot() {
        playVsRobotButton.click();
    }

    /**
     * Introduz o nickname escolhido pelo jogador.
     *
     * @param nickname nickname a introduzir
     */
    public void enterNickname(String nickname) {
        nicknameField.sendKeys(nickname);
    }

    /**
     * Confirma o nickname através do botão Continue.
     */
    public void confirmNickname() {
        continueButton.click();
    }
}
