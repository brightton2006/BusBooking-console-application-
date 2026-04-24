package services;

import interfaces.Payment;
import threads.PaymentThread;
import utils.FileUtil;

public class PaymentService implements Payment {

    private static final String FILE = "data/payments.txt";

    @Override
    public void pay(double amount) {

        System.out.println("💳 Processing payment: " + amount);

        // 🔥 Thread (simulation)
        PaymentThread pt = new PaymentThread();
        pt.start();

        // 🔥 Save payment details
        String record = "PAY" + System.currentTimeMillis() + "," + amount + ",SUCCESS";
        FileUtil.writeToFile(FILE, record);
    }
}