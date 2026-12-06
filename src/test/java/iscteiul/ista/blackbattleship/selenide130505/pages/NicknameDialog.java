package iscteiul.ista.blackbattleship.selenide130505.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.enabled;
import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object da janela de registo de convidado,
 * onde o jogador escolhe o nickname antes de jogar.
 */
public class NicknameDialog {

    @FindBy(css = ".input-xl")
    private SelenideElement nicknameField;

    @FindBy(css = ".p-3 > .btn")
    private SelenideElement continueButton;

    /**
     * Escreve o nickname e confirma. Falha se a janela não aparecer.
     *
     * @param nickname nickname escolhido pelo jogador
     */
    public void chooseNickname(String nickname) {
        nicknameField.shouldBe(visible).setValue(nickname);
        continueButton.shouldBe(visible, enabled).click();
    }

    /**
     * Verifica que a janela do nickname já fechou.
     */
    public void shouldBeClosed() {
        nicknameField.shouldNotBe(visible);
    }

    /**
     * Escreve o nickname e confirma, mas só se o site o pedir.
     * Se o nickname já estiver guardado, não faz nada.
     *
     * @param nickname nickname escolhido pelo jogador
     */
    public void chooseNicknameIfAsked(String nickname) {
        try {
            nicknameField.shouldBe(visible, Duration.ofSeconds(5));
        } catch (AssertionError e) {
            // O site não pediu nickname.
            return;
        }
        chooseNickname(nickname);
    }
}
