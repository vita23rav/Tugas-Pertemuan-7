public class Main {
    public static void main(String[] args) {

        StudentRegistration reg = new StudentRegistration();

        try {
            // 1. Data valid
            reg.register("Budi", 20);

            // 2. Nama kosong
            reg.register("", 22);

            // 3. Umur di bawah 16
            reg.register("Andi", 15);

        } catch (InvalidNameException e) {
            System.out.println("Error Nama: " + e.getMessage());

        } catch (InvalidAgeException e) {
            System.out.println("Error Umur: " + e.getMessage());
        }
    }
}