package Bank_Management_System.Model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Transcation implements Serializable {

    private static final long serialVersionUID = 1L;

    private TranscationType type;
    private double amount;
    private LocalDateTime time;

    public Transcation() {

    }

    public Transcation(TranscationType type,double amount){
        this.type=type;
        this.amount=amount;
        this.time=LocalDateTime.now();
    }

    public TranscationType getType() {
        return type;
    }

    public void setType(TranscationType type) {
        this.type = type;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "Transcation [type=" + type + ", amount=" + amount + ", time=" + time + "]";
    }

}
