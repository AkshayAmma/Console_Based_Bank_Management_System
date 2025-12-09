package Bank_Management_System.Service;

import Bank_Management_System.Model.BankAccount;
import Bank_Management_System.Model.Transcation;

public class TranscationService {
    public void printHistory(BankAccount account) {
        for (Transcation t : account.getTranscations()) {
            System.out.println(t.getType() + " - " + t.getAmount() + " - " + t.getTime());
        }
    }
    
}
