package rma;
import java.util.*;

public class RMAService {
    private List<Order> orders = new ArrayList<>();
    private List<ReturnRequest> requests = new ArrayList<>();
    private List<Refund> refunds = new ArrayList<>();

    // Overloading → createRMA with/without condition
    public ReturnRequest createRMA(String rmaId, String orderId, String reason) {
        return createRMA(rmaId, orderId, reason, "Good");
    }

    public ReturnRequest createRMA(String rmaId, String orderId, String reason, String condition) {
        ReturnRequest request = new ReturnRequest(rmaId, orderId, reason, condition);
        requests.add(request);
        return request;
    }

    public void inspectItem(ReturnRequest request) {
        System.out.println("Inspecting item for RMA " + request.getRmaId() + "...");
        if (request.getCondition().equalsIgnoreCase("Good")) {
            request.approve();
            System.out.println("Item approved for return.");
        } else {
            request.deny();
            System.out.println("Item denied for return.");
        }
    }

    public void processRefund(ReturnRequest request, double amount, boolean card) {
        if (request.getStatus().equals("APPROVED")) {
            Refund refund = card ?
                    new CardRefund("RF" + (refunds.size() + 1), request.getRmaId(), amount) :
                    new WalletRefund("RF" + (refunds.size() + 1), request.getRmaId(), amount);

            refund.processRefund();
            refunds.add(refund);
            request.refund();
        } else {
            System.out.println("Refund cannot be processed. Current status: " + request.getStatus());
        }
    }

    public void loadOrder(Order order) {
        orders.add(order);
    }

    public void printSummary() {
        System.out.println("\n--- RMA & Refund Summary ---");
        for (ReturnRequest r : requests) {
            r.displayRequest();
        }
    }
}
