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
    }
}