package rma;
import java.util.*;

public class RMAppMain {
    public static void main(String[] args) {
        RMAService service = new RMAService();

     
        Order order1 = new Order("O1", "Basser", Arrays.asList("Phone", "Charger"), 15000, new Date());
        service.loadOrder(order1);

        order1.displayOrder();

      
        ReturnRequest r1 = service.createRMA("RMA1", "O1", "Not working", "Good");
        r1.displayRequest();

      
        service.inspectItem(r1);

        
        service.processRefund(r1, 15000, true);

        
        service.printSummary();
    }
}
