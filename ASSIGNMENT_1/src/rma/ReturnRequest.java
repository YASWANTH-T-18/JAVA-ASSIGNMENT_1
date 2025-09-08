package rma;

public class ReturnRequest {
    private String rmaId;
    private String orderId;
    private String reason;
    private String condition;
    private String status; // REQUESTED → APPROVED → REFUNDED

    public ReturnRequest(String rmaId, String orderId, String reason, String condition) {
        this.rmaId = rmaId;
        this.orderId = orderId;
        this.reason = reason;
        this.condition = condition;
        this.status = "REQUESTED";
    }

    public String getRmaId() { return rmaId; }
    public String getOrderId() { return orderId; }
    public String getReason() { return reason; }
    public String getCondition() { return condition; }
    public String getStatus() { return status; }

    public void approve() { this.status = "APPROVED"; }
    public void deny() { this.status = "DENIED"; }
    public void refund() { this.status = "REFUNDED"; }

    public void displayRequest() {
        System.out.println("RMA: " + rmaId + ", Order: " + orderId + ", Reason: " + reason +
                ", Condition: " + condition + ", Status: " + status);
    }
}
