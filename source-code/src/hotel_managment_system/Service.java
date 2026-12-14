package hotel_managment_system;



public class Service {
    private int roomNumber;
    private String serviceType;
    private int duration;
    private int quantity;
    private double price;

    public Service(int roomNumber, String serviceType, int duration, int quantity, double price) {
        this.roomNumber = roomNumber;
        this.serviceType = serviceType;
        this.duration = duration;
        this.quantity = quantity;
        this.price = price;
    }

    public int getRoomNumber() { return roomNumber; }
    public String getServiceType() { return serviceType; }
    public int getDuration() { return duration; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }
}
