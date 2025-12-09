package Bank_Management_System.Model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class BankAccount implements Serializable {
    
    private static final long serialVersionUID = 1L;

    private String accountNumber;
    private String ownerName;
    private double amount;
    
    private List<Transcation> transcations=new ArrayList<>();

     public BankAccount(String accountNumber, String ownerName, double amount) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.amount = amount;
    }


    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountOwnerName() {
        return ownerName;
    }

    public void setAccountOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public double getBalance() {
        return amount;
    }

    public void setBalance(double amount) {
        this.amount = amount;
    }

    public List<Transcation> getTranscations() {
        return transcations;
    }

    public void setTranscations(List<Transcation> transcations) {
        this.transcations = transcations;
    }

    @Override
    public String toString() {
        return "BankAccount [accountNumber=" + accountNumber + ", accountOwnerName=" + ownerName + ", amount="
                + amount + ", transcations=" + transcations + "]";
    }

    
    
    
    
}
