package Model;

import DoublyLinkedList.*;

public class Customer {
    String customerId;
    String customerName;
    String mobileNumber;
    String email;
    String district;
    int age;
    DoublyLinkedList Reservations;

    public Customer(){
        this.Reservations = new DoublyLinkedList();
    }

    public Customer(String customerId, String customerName, String mobileNumber, String email, String district, int age) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.mobileNumber = mobileNumber;
        this.email = email;
        this.district = district;
        this.age = age;
        this.Reservations = new DoublyLinkedList();
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public DoublyLinkedList getReservations() {
        return Reservations;
    }

    public void addReservation(Reservation reservation) {
        Reservations.insert(reservation);
    }

    public void cancelReservation(String reservationId) {
        Reservations.deleteByReservationId(reservationId);
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDistrict() {
        return district;
    }

    public void setDistrict(String district) {
        this.district = district;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Customer Details:\n");
        sb.append("ID: ").append(customerId).append("\n");
        sb.append("Name: ").append(customerName).append("\n");
        sb.append("Mobile: ").append(mobileNumber).append("\n");
        sb.append("Email: ").append(email).append("\n");
        sb.append("District: ").append(district).append("\n");
        sb.append("Age: ").append(age).append("\n");
        sb.append("Reservations: ");

        if (Reservations == null || Reservations.isEmpty()) {
            sb.append("No reservations");
        } else {
            sb.append("[");
            DoublyNode current = Reservations.head;
            while (current != null) {
                Reservation res = (Reservation) current.data;
                sb.append(res.getReservationId());
                current = current.next;
                if (current != null) {
                    sb.append(", ");
                }
            }
            sb.append("]");
        }

        return sb.toString();
    }
}
