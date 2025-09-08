package rma;
import java.util.*;

public class Refund {
    protected String refundId;
    protected String rmaId;
    protected String method;
    protected double amount;
    protected Date processedDate;

    public Refund(String refundId, String rmaId, String method, double amount) {
        this.refundId = refundId;
        this.rmaId = rmaId;
        this.method = method;
        this.amount = amount;
        this.processedDate = new Date();
    }

    public void processRefund() {
        System.out.println("Refund processed via " + method + " for amount " + amount);
    }
}
