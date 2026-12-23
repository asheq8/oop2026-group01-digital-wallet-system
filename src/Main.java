import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        DigitalWallet[] items = new DigitalWallet[3];
        items[0] = new DigitalWallet();
        items[0].setUsername("Sample A");
        items[0].setPaymentLimit(5000);
        items[1] = new DigitalWallet("Sample B", 8000, 3000);
        items[2] = new DigitalWallet("Sample C", 8000, 3000);

        for (int j = 0; j < items.length; j++) {
            System.out.println(items[j]);
        }
        Scanner scanner = new Scanner(System.in);
        int choice = -1;

        do {
            System.out.println("\n--- Digital Wallet Menu ---");
            System.out.println("1. Display all objects");
            System.out.println("2. topUp");
            System.out.println("3. makePayment");
            System.out.println("4. Check balance");
            System.out.println("5. Change paymentLimit");
            System.out.println("0. Exit");
            System.out.print("Select option: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.next();
                choice = -1;
                continue;
            }
            choice = scanner.nextInt();

            DigitalWallet selected = null;
            if (choice >= 2 && choice <= 5) {
                System.out.print("Enter wallet ID: ");
                if (!scanner.hasNextInt()) {
                    System.out.println("Invalid ID. Please enter an integer.");
                    scanner.next();
                    continue;
                }
                int searchId = scanner.nextInt();

                for (DigitalWallet item : items) {
                    if (item.getWalletId() == searchId) {
                        selected = item;
                        break;
                    }
                }
                if (selected == null) {
                    System.out.println("Object not found.");
                    continue;
                }
            }

            switch (choice) {
                case 1:
                    for (int j = 0; j < items.length; j++) {
                        System.out.println(items[j]);
                    }
                    break;

                case 2:
                    System.out.print("Enter topUp amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.next();
                        break;
                    }
                    double topUpAmount = scanner.nextDouble();
                    if (selected.topUp(topUpAmount)) {
                        System.out.println("Accepted; state = " + selected.getBalance());
                    } else {
                        System.out.println("Rejected; unchanged (state = " + selected.getBalance() + ")");
                    }
                    break;

                case 3:
                    System.out.print("Enter payment amount: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.next();
                        break;
                    }
                    double paymentAmount = scanner.nextDouble();
                    if (selected.makePayment(paymentAmount)) {
                        System.out.println("Accepted; state = " + selected.getBalance());
                    } else {
                        System.out.println("Rejected; unchanged (state = " + selected.getBalance() + ")");
                    }
                    break;

                case 4:
                    System.out.println("Current balance: " + selected.getBalance());
                    break;

                case 5:
                    System.out.print("Enter new payment limit: ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid input. Please enter a number.");
                        scanner.next();
                        break;
                    }
                    double newLimit = scanner.nextDouble();
                    double prevLimit = selected.getPaymentLimit();
                    selected.setPaymentLimit(newLimit);
                    if (selected.getPaymentLimit() == prevLimit && newLimit != prevLimit) {
                        System.out.println("Rejected; unchanged (limit = " + selected.getPaymentLimit() + ")");
                    } else {
                        System.out.println("Accepted; limit = " + selected.getPaymentLimit());
                    }
                    break;


                case 0:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid option.");
                    break;
            }
        } while (choice != 0);

        scanner.close();

    }
}