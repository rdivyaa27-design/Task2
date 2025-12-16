import java.util.Scanner;
abstract class Room {
    private int days;   

    public void setDays(int days) {
        this.days = days;
    }

    public int getDays() {
        return days;
    }

    abstract String getRoomType();     
    abstract double getPrice();        

    public double calculateBill() {
        return getPrice() * getDays();
    }
}
class SingleRoom extends Room {
    public String getRoomType() {
        return "Single Room";
    }

    public double getPrice() {
        return 1000;
    }
}

class DoubleRoom extends Room {
    public String getRoomType() {
        return "Double Room";
    }

    public double getPrice() {
        return 1800;
    }
}

class DeluxeRoom extends Room {
    public String getRoomType() {
        return "Deluxe Room";
    }

    public double getPrice() {
        return 2500;
    }
}
public class HotelReservationSystem {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Room room = null;   

        System.out.println("=== Hotel Reservation System ===");
        System.out.println("1. Single Room (Rs.1000/day)");
        System.out.println("2. Double Room (Rs.1800/day)");
        System.out.println("3. Deluxe Room (Rs.2500/day)");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                room = new SingleRoom();
                break;
            case 2:
                room = new DoubleRoom();
                break;
            case 3:
                room = new DeluxeRoom();
                break;
            default:
                System.out.println("Invalid Choice!");
                System.exit(0);
        }

        System.out.print("Enter number of days: ");
        int days = sc.nextInt();
        room.setDays(days);

        System.out.println("\n--- Booking Details ---");
        System.out.println("Room Type : " + room.getRoomType());
        System.out.println("Days      : " + room.getDays());
        System.out.println("Total Bill: Rs." + room.calculateBill());

        sc.close();
    }
}
