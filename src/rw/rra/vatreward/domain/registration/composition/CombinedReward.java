package rw.rra.vatreward.domain.registration.composition;
import  rw.rra.vatreward.domain.consumer.profile.Consumer;
import rw.rra.vatreward.domain.invoice.ebm.EBMInvoice;
public class CombinedReward {
    Consumer consumer = new Consumer();
    EBMInvoice ebmInvoice = new EBMInvoice();
    public CombinedReward(Consumer consumer, EBMInvoice ebmInvoice) {
        this.consumer = consumer;
        this.ebmInvoice = ebmInvoice;
    }
    public Consumer getConsumer() {
        return consumer;
    }
    public void setConsumer(Consumer consumer) {
        this.consumer = consumer;
    }
    public EBMInvoice getEbmInvoice() {
        return ebmInvoice;
    }
    public void setEbmInvoice(EBMInvoice ebmInvoice) {
        this.ebmInvoice = ebmInvoice;
    }

    


    
}
