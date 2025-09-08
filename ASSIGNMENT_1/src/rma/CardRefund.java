package rma;

public class CardRefund extends Refund {
    public CardRefund(String refundId, String rmaId, double amount) {
        super(refundId, rmaId, "Card", amount);
    }

    @Override
    public void processRefund() {
        System.out.println("Card refund of Rs." + amount + " processed successfully!");
    }
}
