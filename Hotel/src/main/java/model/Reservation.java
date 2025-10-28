package model;
import java.time.LocalDate;

public class Reservation {
    private int id;
    private String name;
    private String phone;
    private String roomType;
    private LocalDate checkIn;
    private LocalDate checkOut;

    public Reservation() {}
    public Reservation(int id, String name, String phone, String roomType, LocalDate checkIn, LocalDate checkOut) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.roomType = roomType;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getRoomType() { return roomType; }
    public LocalDate getCheckIn() { return checkIn; }
    public LocalDate getCheckOut() { return checkOut; }

    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setRoomType(String roomType) { this.roomType = roomType; }
    public void setCheckIn(LocalDate checkIn) { this.checkIn = checkIn; }
    public void setCheckOut(LocalDate checkOut) { this.checkOut = checkOut; }
}
