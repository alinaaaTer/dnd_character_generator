import controller.CharacterController;
import view.CharacterView;

public class Main {
    public static void main(String[] args) {
        CharacterView view = new CharacterView();
        new CharacterController(view);
        view.setVisible(true);
    }
}
