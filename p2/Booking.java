package p2;

public class Booking {
    int id;
    String user;
    String route;
    int row, col;

    Booking(int id, String user, String route, int row, int col) {
        this.id = id;
        this.user = user;
        this.route = route;
        this.row = row;
        this.col = col;
    }
}