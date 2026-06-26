import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

/**
 * Created by brian on 9/20/15.
 */
public class ShooterGKListener implements KeyListener {
    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()){
            case KeyEvent.VK_S:
                ShooterGame.shooter.shoot();
                break;
            case KeyEvent.VK_RIGHT:
                ShooterGame.shooter.moveForward();
                break;
            case KeyEvent.VK_UP:
                ShooterGame.shooter.jumpUp();
                break;
            case KeyEvent.VK_DOWN:
                ShooterGame.shooter.lieDown();
                break;
            case KeyEvent.VK_LEFT:
                ShooterGame.shooter.moveBackward();
                break;
            case KeyEvent.VK_SPACE:
                ShooterGame.startGame();
                break;
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

    }
}
