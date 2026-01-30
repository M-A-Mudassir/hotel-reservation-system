import java.sql.*;
import java.util.Properties;
import java.util.Scanner;
import java.io.FileInputStream;

public class HotelReservationSystem {
    public static void main(String[] args)throws ClassNotFoundException,SQLException{
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        }catch (ClassNotFoundException e){
            System.out.println(e.getMessage());
        }
        try{
            Connection con =getConnection();
            Statement stmt = con.createStatement();
            Scanner sc = new Scanner(System.in);
            while(true){
                System.out.println("Hotel Management Menu:");
                System.out.println("1. Reserve a room");
                System.out.println("2. View Reservation");
                System.out.println("3. Get room number");
                System.out.println("4. update Reservation");
                System.out.println("5.Delete Reservation");
                System.out.println("0. Exit");
                System.out.print("Enter an Option:");
                int choice = sc.nextInt();
                switch(choice){
                    case 1:
                        reserveRoom(con,sc,stmt);
                        break;
                    case 2:
                        viewReservation(con,stmt);
                        break;
                    case 3:
                        getRoomNumber(con,sc,stmt);
                        break;
                    case 4:
                        updateReservation(con,sc,stmt);
                        break;
                    case 5:
                        deleteReservation(con,sc,stmt);
                        break;
                    case 0:
                        exit();
                        return;
                    default:
                        System.out.println("Invalid Option Try again...");
                }

            }
        }catch(SQLException | InterruptedException e){
            System.out.println(e.getMessage());
        }
    }
    private static void reserveRoom(Connection con,Scanner sc ,Statement stmt) throws SQLException {
        sc.nextLine();
        System.out.print("Enter name:");
        String guestName = sc.nextLine();
        System.out.print("Enter Room Number:");
        int roomNo = sc.nextInt();
        System.out.print("Enter Phone Number:");
        String phNo = sc.next();
        String query = "INSERT INTO reservation (guest_name, room_number, contact_number) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(query);
        ps.setString(1, guestName);
        ps.setInt(2, roomNo);
        ps.setString(3, phNo);;

        try{
            int row = ps.executeUpdate();
            if(row > 0){
                System.out.println("Reservation Successful");
            }else{
                System.out.println("Reservation failed");
            }
        }catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }
    private static Connection getConnection() throws SQLException {
        Properties props = new Properties();

        try (FileInputStream fis = new FileInputStream("db.properties")) {
            props.load(fis);
        } catch (Exception e) {
            throw new RuntimeException("Failed to load db.properties", e);
        }

        return DriverManager.getConnection(
                props.getProperty("db.url"),
                props.getProperty("db.username"),
                props.getProperty("db.password")
        );
    }
    private static void viewReservation(Connection con,Statement stmt) throws SQLException{
        String query = "select * from reservation";
        try{
            ResultSet res = stmt.executeQuery(query);
            System.out.println("Current Reservations:");
            while(res.next()){
                int resId = res.getInt("reservation_id");
                String guestName = res.getString("guest_name");
                int roomNo = res.getInt("room_number");
                int phNo = res.getInt("contact_number");
                String reservationDate = res.getTimestamp("reservation_data").toString();
                System.out.println(resId +" "+guestName+" "+roomNo+" "+reservationDate);
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    private static void getRoomNumber(Connection con,Scanner sc, Statement stmt){
        try {
            System.out.print("Enter Reservation ID:");
            int resId = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter Guest Name:");
            String guestName = sc.next();
            String query = "SELECT room_number FROM reservation WHERE reservation_id=? AND guest_name=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, resId);
            ps.setString(2, guestName);
            ResultSet res = ps.executeQuery();

            if(res.next()) {
                int roomNo = res.getInt("room_number");
                System.out.println("Room Number for Reservation Id "+resId+" is :"+roomNo);
            }else{
                System.out.println("Reservation not found for the given Id");
            }
        }catch(SQLException e){
                e.printStackTrace();
        }
    }
    private static void updateReservation(Connection con,Scanner sc,Statement stmt){
        try{
            System.out.print("Enter Reservation Id to update:");
            int resId = sc.nextInt();
            sc.nextLine();
            if(!reservationExists(con,resId,stmt)){
                System.out.println("Reservation Id not found for the given Id");
                return;
            }
            System.out.println("Enter the Details");
            System.out.print("Enter GuestName :");
            String guestName = sc.next();
            System.out.print("Enter Room Number :");
            int roomNo = sc.nextInt();
            System.out.print("Enter contact Number :");
            sc.nextLine();
            String phNo = sc.nextLine();
            String query = "UPDATE reservation SET guest_name=?, room_number=?, contact_number=? WHERE reservation_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, guestName);
            ps.setInt(2, roomNo);
            ps.setString(3, phNo);
            ps.setInt(4, resId);

            int row = ps.executeUpdate();

            if(row > 0){
                System.out.println("Update successful");
            }else{
                System.out.println("Reservation update failed");
            }
        }catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
    private static void deleteReservation(Connection con,Scanner sc,Statement stmt){
        try{
            System.out.print("Enter Reservation Id for Deleting :");
            int resId = sc.nextInt();
            if(!reservationExists(con,resId,stmt)){
                System.out.println("Reservation not Found for this Id");
                return;
            }
            String query = "DELETE FROM reservation WHERE reservation_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, resId);
            int k = ps.executeUpdate();
            if(k > 0){
                System.out.println("Reservation Deleted Successfully");
            }else{
                System.out.println("Reservation Deletion failed");
            }
        }catch(SQLException e){
            System.out.println(e.getMessage());
        }
    }
    private static boolean reservationExists(Connection con, int resId, Statement stmt){
        try{
            String query = "SELECT reservation_id FROM reservation WHERE reservation_id=?";
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, resId);
            ResultSet res = ps.executeQuery();
            return res.next();
        }catch(SQLException e){
            System.out.println(e.getMessage());
            return false;
        }
    }

    private static void exit() throws InterruptedException{
        System.out.println("Exiting System");
        int i=5;
        while(i-- > 0){
            System.out.print(".");
            Thread.sleep(450);
        }
        System.out.println();
    }
}