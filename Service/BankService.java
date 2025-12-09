package Bank_Management_System.Service;



import java.util.Map;

import Bank_Management_System.Model.BankAccount;
import Bank_Management_System.Model.Transcation;
import Bank_Management_System.Model.TranscationType;
import Bank_Management_System.util.FileUtil;

public class BankService {
    private Map<String, BankAccount> accounts ;

    public BankService()
    {
        accounts=FileUtil.loadAccounts();
    }

    public BankAccount createAccount(String accNo, String name, double amount) {
        BankAccount bankAccount = new BankAccount(accNo, name, amount);
        accounts.put(accNo, bankAccount);
        FileUtil.saveAccounts(accounts);
        return bankAccount;
    }

    public BankAccount getAccount(String accNo) {
        return accounts.get(accNo);
    }

    public void deposit(BankAccount account, double amount) {
        double newBalance = account.getBalance() + amount;

        account.setBalance(newBalance);

        account.getTranscations().add(new Transcation(TranscationType.DEPOSIT, amount));
        FileUtil.saveAccounts(accounts);
    }

    public boolean withdraw(BankAccount account, double amount) {
        if (account.getBalance() >= amount) {
            account.setBalance(account.getBalance() - amount);
            account.getTranscations().add(new Transcation(TranscationType.WITHDRAW, amount));
            FileUtil.saveAccounts(accounts);
            return true;
        }
        return false;
    }

    public boolean transfer(BankAccount from,BankAccount to,double amount)
    {
        if(withdraw(from, amount)){
            deposit(to, amount);
            return true;
        }
        return false;
    }
}
