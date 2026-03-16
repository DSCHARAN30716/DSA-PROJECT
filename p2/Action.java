package p2;
public class Action {
    String type;
    Bus bus;
    int row, col;

    Action(String type, Bus bus, int row, int col) {
        this.type = type;
        this.bus = bus;
        this.row = row;
        this.col = col;
    }
}