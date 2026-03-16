package p2;
public class Bus {

    String route;
    int price;
    int[][] seats = new int[3][4]; // 0 = Free, 1 = Booked

    Bus(String route, int price) {
        this.route = route;
        this.price = price;
    }

    void showSeats() {
        System.out.println("Seat Layout (0=Free, 1=Booked)");
        for (int[] row : seats) {
            for (int s : row)
                System.out.print(s + " ");
            System.out.println();
        }
    }

    boolean isSeatFree(int r, int c) {
        return seats[r][c] == 0;
    }

    void bookSeat(int r, int c) {
        seats[r][c] = 1;
    }

    void cancelSeat(int r, int c) {
        seats[r][c] = 0;
    }
}