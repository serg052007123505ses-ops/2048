package Game2048;



import javax.swing.*;

public class Main1 {
    public static void main(String[] args) {
        JFrame game = new JFrame();
        Model1 model = new Model1();
        Print print = new Print("Hello");
        print.print(print);
        Controller1 controller = new Controller1(model);
        game.setTitle("2048");
        game.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        game.setSize(450, 500);
        game.setResizable(false);

        game.add(controller.getView());
        game.setLocationRelativeTo(null);
        game.setVisible(true);


    }
}
