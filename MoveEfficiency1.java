package Game2048;



public class MoveEfficiency1 implements Comparable<MoveEfficiency1>{
    private int numberOfEmptyTiles;
    private int score;
    private Move1 move;

    public MoveEfficiency1(int numberOfEmptyTiles, int score, Move1 move) {
        this.numberOfEmptyTiles = numberOfEmptyTiles;
        this.score = score;
        this.move = move;
    }

    public Move1 getMove() {
        return move;
    }

    @Override
    public int compareTo(MoveEfficiency1 o) {
        if (numberOfEmptyTiles > o.numberOfEmptyTiles) {
            return 1;
        } else if (numberOfEmptyTiles < o.numberOfEmptyTiles) {
            return -1;
        } else {
            if (score > o.score) {
                return 1;
            } else if (score < o.score) {
                return -1;
            }
        }
        return 0;
    }

}
