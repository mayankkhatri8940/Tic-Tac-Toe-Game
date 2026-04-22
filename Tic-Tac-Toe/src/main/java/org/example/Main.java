import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }

    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        int slot = scanner.nextInt();
        return slot;
    }
}