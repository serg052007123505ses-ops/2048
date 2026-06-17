package Game2048;



import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class Controller1 extends KeyAdapter {
    private Model1 model;
    private View1 view;
    private static final int WINNING_TILE = 2048;

    public Controller1(Model1 model) {
        view = new View1(this);
        this.model = model;
    }

    public Tile1[][] getGameTiles() {
        return model.getGameTiles();
    }

    public View1 getView() {
        return view;
    }

    public int getScore() {
        return model.score;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            resetGame();
        }
        if (!model.canMove()) {
            view.isGameLost = true;
        }

        if (!view.isGameWon && !view.isGameLost) {
            switch (e.getKeyCode()) {
                case KeyEvent.VK_LEFT:
                    model.left();
                    break;
                case KeyEvent.VK_RIGHT:
                    model.right();
                    break;
                case KeyEvent.VK_DOWN:
                    model.down();
                    break;
                case KeyEvent.VK_UP:
                    model.up();
                    break;
            }
        }

        if (model.maxTile == WINNING_TILE) {
            view.isGameWon = true;
        }
        if(e.getKeyCode() == KeyEvent.VK_Z){
            model.rollback();
        }
        if(e.getKeyCode() == KeyEvent.VK_R){
            model.randomMove();

        }if(e.getKeyCode() == KeyEvent.VK_A){
            model.autoMove();
        }

        view.repaint();
    }

    public void resetGame() {
        model.score = 0;
        view.isGameWon = false;
        view.isGameLost = false;
        model.resetGameTiles();
    }
}
