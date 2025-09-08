package rma;

public class WalletRefund extends Refund {
    public WalletRefund(String refundId, String rmaId, double amount) {
        super(refundId, rmaId, "Wallet", amount);
    }

    @Override
    public void processRefund() {
        System.out.println("Wallet refund of Rs." + amount + " credited successfully!");
    }
}
