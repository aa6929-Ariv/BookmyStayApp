public class BookMyStayApp {

    public static void main(String[] args) {

        // create service objects
        UserService userService = new UserService();
        StayService stayService = new StayService();
        BookingService bookingService = new BookingService();

        // ---- USE CASE 1: Register User ----
        User user = userService.registerUser("Rahul", "rahul@email.com");

        // ---- USE CASE 2: Search Stay ----
        Stay stay = stayService.searchStay("Mumbai");

        // ---- USE CASE 3: Book Stay ----
        Booking booking = bookingService.bookStay(user, stay, 2);

        // ---- USE CASE 4: View Booking ----
        System.out.println("Booking Successful!");
        System.out.println("User: " + user.getName());
        System.out.println("Location: " + stay.getLocation());
        System.out.println("Rooms: " + booking.getRooms());
    }
}