package Model;

import java.util.Arrays;
import java.util.List;

public class Reservation {
    String customerId;
    String busId;
    List<Integer> seatNumbers;
    String reservationId;

    public Reservation() {}

    Reservation(String customerId, String busId, List<Integer> seatNumbers) {
        this.customerId = customerId;
        this.busId = busId;
        this.seatNumbers = seatNumbers;
    }

    public void setReservationId(String reservationId) {
        this.reservationId = reservationId;
    }

    public String getReservationId() {
        return reservationId;
    }

    public List<Integer> getSeatNumbers() {
        return seatNumbers;
    }

    public String getBusId() {
        return busId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setBusId(String busId) {
        this.busId = busId;
    }

    public void setSeatNumbers(List<Integer> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    @Override
    public String toString() {
        return "Reservation Details:\n" +
                "Reservation ID: " + reservationId + "\n" +
                "Customer ID: " + customerId + "\n" +
                "Bus ID: " + busId + "\n" +
                "Seat Numbers: " + seatNumbers;
    }

}
