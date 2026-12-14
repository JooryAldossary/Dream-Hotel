/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hotel_managment_system;



public class CurrentUser {
   private static String nationalID;
   private static int RoomNumber;
    public static void setNationalID(String id) {
        nationalID = id;
    }

    public static String getNationalID() {
        return nationalID;
    }   

    public static void setRoomNumber(int RN) {
    RoomNumber = RN;
}

    public static int getRoomNumber() {
        return RoomNumber;
    }
}
