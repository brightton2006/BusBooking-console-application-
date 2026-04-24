package threads;

public class PaymentThread extends Thread {
    public void run() {
        System.out.println("Processing payment...");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {}
        System.out.println("Payment Successful!");
    }
}