package rw.rra.vatreward.domain.invoice.base;

public abstract class AbstractInvoice {
    

    public void invoiceDetails(String invoiceId, String userId, double amount) {
        System.out.println("Invoice ID: " + invoiceId);
        System.out.println("User ID: " + userId);
        System.out.println("Amount: " + amount);
    }

    public abstract void displayInvoice(String invoiceId);

    
}
