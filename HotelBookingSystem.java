import java.util.Scanner;
class Room {
    int roomNumber;
    boolean isBooked;
    String customerName;
    int customerId;
    int days;
    String roomType;
    Room(int roomNumber, String roomType) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.isBooked = false;
        this.customerName = "";
        this.customerId = 0;
        this.days = 0;
    }
}
public class HotelBookingSystem {
    static Scanner sc = new Scanner(System.in);
    static Room[] rooms = new Room[6];
    static int acPrice = 2000;
    static int nonAcPrice = 1000;
    static int customerCounter = 101;
    public static void main(String[] args) 
    {
        // Initialize Rooms
        rooms[0] = new Room(1, "AC");
        rooms[1] = new Room(2, "AC");
        rooms[2] = new Room(3, "AC");
        rooms[3] = new Room(4, "Non-AC");
        rooms[4] = new Room(5, "Non-AC");
        rooms[5] = new Room(6, "Non-AC");
        int choice = 0;
        do {

            System.out.println("\n=================================");
            System.out.println(" HOTEL BOOKING MANAGEMENT SYSTEM ");
            System.out.println("=================================");
            System.out.println("1. View Available Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. View Customer Details");
            System.out.println("4. Generate Bill");
            System.out.println("5. Check Out");
            System.out.println("6. Exit");
            System.out.print("\nEnter Your Choice: ");
            try 
            {
                choice = sc.nextInt();
                switch (choice) 
                {
                    case 1:
                        viewRooms();
                        break;
                    case 2:
                        bookRoom();
                        break;
                    case 3:
                        customerDetails();
                        break;
                    case 4:
                        generateBill();
                        break;
                    case 5:
                        checkOut();
                        break;
                    case 6:
                        System.out.println("\nThank You For Using The System!");
                        break;
                    default:
                        System.out.println("\nInvalid Choice!");
                }
            } 
            catch (Exception e) 
            {
                System.out.println("\nInvalid Input! Please Enter Numbers Only.");
                sc.nextLine();
            }
        } 
        while (choice != 6);
    }
    // View Rooms
    static void viewRooms() 
    {
        boolean found = false;
        System.out.println("\n========= AVAILABLE ROOMS =========");
        for (Room room : rooms) 
        {
            if (!room.isBooked) 
            {
                found = true;
                System.out.println("Room Number : " + room.roomNumber);
                System.out.println("Room Type   : " + room.roomType);
                if (room.roomType.equals("AC")) 
                {
                    System.out.println("Price/Day   : " + acPrice);
                } 
                else 
                {
                    System.out.println("Price/Day   : " + nonAcPrice);
                }
                System.out.println("-----------------------------------");
            }
        }
        if (!found) 
        {
            System.out.println("No Rooms Available!");
        }
    }
    // Book Room
    static void bookRoom() 
    {
        System.out.print("\nEnter Room Number To Book: ");
        int roomNo = sc.nextInt();
        if (roomNo < 1 || roomNo > rooms.length) 
        {
            System.out.println("Invalid Room Number!");
            return;
        }
        Room room = rooms[roomNo - 1];
        if (room.isBooked) 
        {
            System.out.println("Room Already Booked!");
        } 
        else 
        {
            sc.nextLine();
            System.out.print("Enter Customer Name: ");
            room.customerName = sc.nextLine();
            System.out.print("Enter Number Of Days: ");
            room.days = sc.nextInt();
            room.customerId = customerCounter++;
            room.isBooked = true;
            System.out.println("\nRoom Booked Successfully!");
            System.out.println("Customer ID : " + room.customerId);
            System.out.println("Room Type   : " + room.roomType);
        }
    }
    // Customer Details
    static void customerDetails() 
    {
        boolean found = false;
        System.out.println("\n========= CUSTOMER DETAILS =========");
        for (Room room : rooms) 
        {
            if (room.isBooked) 
            {
                found = true;
                System.out.println("Customer ID   : " + room.customerId);
                System.out.println("Customer Name : " + room.customerName);
                System.out.println("Room Number   : " + room.roomNumber);
                System.out.println("Room Type     : " + room.roomType);
                System.out.println("Days Stayed   : " + room.days);
                System.out.println("------------------------------------");
            }
        }
        if (!found) 
        {
            System.out.println("No Customers Found!");
        }
    }
    // Generate Bill
    static void generateBill() 
    {
        System.out.print("\nEnter Room Number: ");
        int roomNo = sc.nextInt();
        if (roomNo < 1 || roomNo > rooms.length) 
        {
            System.out.println("Invalid Room Number!");
            return;
        }
        Room room = rooms[roomNo - 1];
        if (!room.isBooked) 
        {
            System.out.println("Room Not Booked!");
        } 
        else 
        {
            int price;
            if (room.roomType.equals("AC")) 
            {
                price = acPrice;
            } 
            else 
            {
                price = nonAcPrice;
            }
            int subtotal = room.days * price;
            double gst = subtotal * 0.18;
            double totalBill = subtotal + gst;
            System.out.println("\n============= BILL DETAILS =============");
            System.out.println("Customer ID       : " + room.customerId);
            System.out.println("Customer Name     : " + room.customerName);
            System.out.println("Room Number       : " + room.roomNumber);
            System.out.println("Room Type         : " + room.roomType);
            System.out.println("Days Stayed       : " + room.days);
            System.out.println("Price Per Day     : " + price);
            System.out.println("----------------------------------------");
            System.out.println("Subtotal          : " + subtotal);
            System.out.println("GST (18%)         : " + gst);
            System.out.println("Total Bill Amount : " + totalBill);
        }
    }
    // Check Out
    static void checkOut() 
    {
        System.out.print("\nEnter Room Number For Check-Out: ");
        int roomNo = sc.nextInt();
        if (roomNo < 1 || roomNo > rooms.length) 
        {
            System.out.println("Invalid Room Number!");
            return;
        }
        Room room = rooms[roomNo - 1];
        if (!room.isBooked) 
        {
            System.out.println("Room Already Empty!");
        } 
        else 
        {
            room.isBooked = false;
            room.customerName = "";
            room.customerId = 0;
            room.days = 0;
            System.out.println("Check-Out Successful!");
        }
    }
}
