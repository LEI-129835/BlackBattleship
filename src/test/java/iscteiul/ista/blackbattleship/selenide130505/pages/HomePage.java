package iscteiul.ista.blackbattleship.selenide130505.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;

/**
 * Page Object da página inicial do Battleship Online.
 * Permite escolher o modo de jogo: contra o robot,
 * com um amigo ou online contra um jogador aleatório.
 */
public class HomePage {

    @FindBy(css = ".w-100:nth-child(1) > .btn-lg .flex-grow-1")
    private SelenideElement playWithFriendButton;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playVsRobotButton;

    @FindBy(css = ".fw-normal:nth-child(2)")
    private SelenideElement playOnlineButton;

    /**
     * Clica em "Play vs robot".
     */
    public void startGameVsRobot() {
        playVsRobotButton.shouldBe(visible).click();
    }

    /**
     * Clica em "Play with a friend".
     */
    public void startGameWithFriend() {
        playWithFriendButton.shouldBe(visible).click();
    }

    /**
     * Clica em "Play online", para jogar contra um jogador aleatório.
     */
    public void startGameOnline() {
        playOnlineButton.shouldBe(visible).click();
    }
}
