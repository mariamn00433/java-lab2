public class Task3_TimesTable {
    public static void main(String[] args) {

        System.out.println("Multiplication Table (1 to 5):\n");

        // Header Row
        System.out.print("   ");
        for (int i = 1; i <= 5; i++) {
            System.out.printf("%4d", i);
        }
        System.out.println();

        // Table
        for (int i = 1; i <= 5; i++) {
            System.out.printf("%2d ", i); // Row header

            for (int j = 1; j <= 5; j++) {
                System.out.printf("%4d", i * j);
            }

            System.out.println();
        }
    }
}