public class zad16 {
    public static void main(String[] args) {
        ReservationService service = new ReservationService(5);

        try {
            service.reserve(3);
            service.reserve(4);
        } catch (SeatAlreadyReservedException e) {
            System.out.println(e.getMessage());
        }

        try {

            service.reserve(1);
        } catch (InvalidSeatException e) {

            System.out.println(e.getMessage());
        } catch (SeatAlreadyReservedException e) {
            System.out.println(e.getMessage());
        }
    }
}

class Seat {
    private int number;
    private boolean reserved;

    public Seat(int number) {
        this.number = number;
    }

    public int getNumber() {
        return number;
    }

    public boolean isReserved() {
        return reserved;
    }

    public void reserve() {
        reserved = true;
    }
}

// unchecked, jak będzie złe miejsce to da poprostu error
class InvalidSeatException extends RuntimeException {
    public InvalidSeatException(String message) {
        super(message);
    }
}

//trzeba sprawdzać, bo już jest aktualnie zarezerwowane i przy zmianie może ustawić null
class SeatAlreadyReservedException extends Exception {
    public SeatAlreadyReservedException(String message) {
        super(message);
    }
}

class ReservationService {
    private Seat[] seats;

    public ReservationService(int count) {

        seats = new Seat[count];
        for (int i = 0; i < count; i++) {
            seats[i] = new Seat(i + 1);
        }
    }

    public void reserve(int seatNumber) throws SeatAlreadyReservedException {
        if (seatNumber < 1 || seatNumber > seats.length) {
            throw new InvalidSeatException("Nie ma miejsca nr: " + seatNumber);
        }

        Seat seat = seats[seatNumber - 1];

        if (seat.isReserved()) {
            throw new SeatAlreadyReservedException("Miejsce " + seatNumber + " juz zajete");
        }

        seat.reserve();

        System.out.println("Zarezerwowano miejsce " + seatNumber);
    }
}
