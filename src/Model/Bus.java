package Model;

import HashMap.MyHashMap;
import Queue.MyQueue;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Bus {
    String busId;
    int totalSeats;
    String startDistrict;
    String endDistrict;
    LocalDateTime startingDateTime;
    Double fare;
    MyHashMap<Integer, MyQueue> registeredSeatNums;
    public List<Integer> seatsAvailableNow;

    public Bus() {
        seatsAvailableNow = new ArrayList<>();
    }

    Bus(String busId, int totalSeats, String startDistrict, String endDistrict, LocalDateTime startingDateTime, Double fare) {
        this.busId = busId;
        this.totalSeats = totalSeats;
        this.startDistrict = startDistrict;
        this.endDistrict = endDistrict;
        this.startingDateTime = startingDateTime;
        this.fare = fare;
        seatsAvailableNow  = new ArrayList<Integer>();
    }

    public String getBusId() {
        return busId;
    }

    public void setBusId(String busId) {
        this.busId = busId;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public String getStartDistrict() {
        return startDistrict;
    }

    public void setStartDistrict(String startDistrict) {
        this.startDistrict = startDistrict;
    }

    public String getEndDistrict() {
        return endDistrict;
    }

    public void setEndDistrict(String endDistrict) {
        this.endDistrict = endDistrict;
    }

    public LocalDateTime getStartingDateTime() {
        return startingDateTime;
    }

    public void setStartingDateTime(LocalDateTime startingDateTime) {
        this.startingDateTime = startingDateTime;
    }

    public Double getFare() {
        return fare;
    }

    public void setFare(Double fare) {
        this.fare = fare;
    }

    public MyHashMap<Integer, MyQueue> getRegisteredSeatNums() {
        return registeredSeatNums;
    }

    public void setRegisteredSeatNums(MyHashMap<Integer, MyQueue> registeredSeatNums) {
        this.registeredSeatNums = registeredSeatNums;
    }

    public void addRegisteredSeatNums(List<Integer> registeredSeatNumsAddition) {
        // wait queue for seat is created when the seat is created itself
        if(registeredSeatNums == null) {
            registeredSeatNums = new MyHashMap<Integer, MyQueue>();
        }

        for (Integer seatNum : registeredSeatNumsAddition) {
            if((seatNum > totalSeats) || (seatNum < 1)) {
                System.out.println("Invalid seat number!");
                continue;
            }

            registeredSeatNums.put(seatNum, new MyQueue());
        }
    }

    public void addRegistrationFromQueue(int seatNum) {
        if (registeredSeatNums == null || seatsAvailableNow == null) return;

        MyQueue queue = registeredSeatNums.get(seatNum);
        if (queue != null && !queue.isEmpty()) {
            queue.dequeue(); // Remove the next customer from the wait queue
            seatsAvailableNow.remove((Integer) seatNum); // Mark seat as no longer available
        }
    }

    public boolean isCustomerFirstInQueue(int seatNum, String customerId) {
        if (registeredSeatNums == null) return false;

        MyQueue queue = registeredSeatNums.get(seatNum);
        if (queue == null || queue.isEmpty()) return false;

        Object firstInQueue = queue.peek();
        return customerId.equals(firstInQueue);
    }


    public void removeSeatRegistration(List<Integer> cancelRegisteredSeatNumbers) {
        if (registeredSeatNums == null || cancelRegisteredSeatNumbers == null) return;

        for (Integer seatNum : cancelRegisteredSeatNumbers) {
            if (registeredSeatNums.get(seatNum) != null) {
                MyQueue queue = registeredSeatNums.get(seatNum);
                if (queue.isEmpty()) {
                    registeredSeatNums.delete(seatNum); // key - value pair deleted (number, hashmap)
                } else {
                    if (!seatsAvailableNow.contains(seatNum)) {
                        seatsAvailableNow.add(seatNum);
                        System.out.println("Seat " + seatNum + " from bus " + getBusId() + " is available now!");
                    }
                }
            }
        }
    }

    public boolean isCurrentlyRegistered(int seatNum) {
        return registeredSeatNums != null && registeredSeatNums.get(seatNum) != null;
    }

    public void addToWaitingQueue(int seatNum, String customerId) {
        if ((!isCurrentlyRegistered(seatNum)) || (seatsAvailableNow.contains(seatNum))) {
            System.out.println("You can directly register seat. No need to wait in the Queue.!");
            return;
        }

        MyQueue queue = registeredSeatNums.get(seatNum);

        queue.enqueue(customerId);
        System.out.println("Person \"" + customerId + "\" added to wait queue for seat " + seatNum);
    }

    public boolean isSeatAvailableNow(int seatNum) {
        return seatsAvailableNow != null && seatsAvailableNow.contains(seatNum);  // Add check for whether if it is not booked
    }

    public boolean queueIsEmpty(int seat) {
        return registeredSeatNums != null && registeredSeatNums.get(seat) != null && registeredSeatNums.get(seat).isEmpty();
    }


    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Bus Details:\n");
        sb.append("Bus ID: ").append(busId).append("\n");
        sb.append("Total Seats: ").append(totalSeats).append("\n");
        sb.append("Start District: ").append(startDistrict).append("\n");
        sb.append("End District: ").append(endDistrict).append("\n");
        sb.append("Starting Time: ").append(startingDateTime != null ? startingDateTime.toString() : "Not Set").append("\n");
        sb.append("Fare: ").append(fare).append("\n");
        sb.append("Registered Seat Numbers: ");

        if (registeredSeatNums == null || registeredSeatNums.isEmpty()) {
            sb.append("None");
        } else {
            sb.append(registeredSeatNums);
        }

        return sb.toString();
    }

}
