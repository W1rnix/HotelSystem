public class Main {
    public static void main(String[] args) {
        Guest guest = new Guest("Іван", "Петренко", "AB123456", "+380501234567", "ivan@example.com");
        Room room = new Room(101, "Люкс", "Premium", 1500.0);
        Booking booking = new Booking("2023-10-01", "2023-10-05", "Іван Петренко", 101, "Заброньовано");
        Staff staff = new Staff("Олена Коваль", "Адміністратор", "09:00-18:00", "+380971112233");
        Service service = new Service("Сніданок", "Континентальний", 200.0);
        Payment payment = new Payment("2023-10-01", 4500.0, "Іван Петренко", "Карта");

        System.out.println(guest);
        System.out.println(room);
        System.out.println(booking);
        System.out.println(staff);
        System.out.println(service);
        System.out.println(payment);
    }
}
