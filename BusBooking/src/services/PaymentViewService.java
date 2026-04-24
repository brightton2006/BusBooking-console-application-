package services;

import utils.FileUtil;
import java.util.*;

public class PaymentViewService {

    private static final String FILE = "data/payments.txt";

    public void viewAllPayments() {

        List<String> payments = FileUtil.readFile(FILE);

        if (payments.isEmpty()) {
            System.out.println("⚠ No payments found!");
            return;
        }

        System.out.println("\n💳 PAYMENT HISTORY:");

        for (String p : payments) {
            String[] data = p.split(",");

            System.out.println("-------------------------");
            System.out.println("Payment ID : " + data[0]);
            System.out.println("Amount     : " + data[1]);
            System.out.println("Status     : " + data[2]);
        }
    }
}