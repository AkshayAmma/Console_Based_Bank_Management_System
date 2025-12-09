package Bank_Management_System;

import Bank_Management_System.Model.BankAccount;
import Bank_Management_System.Service.BankService;
import Bank_Management_System.Service.TranscationService;
import Bank_Management_System.util.InputUtil;

public class Main {
    public static void main(String[] args) {
        BankService bankService = new BankService();
        TranscationService transactionService = new TranscationService();

        while (true) {
            System.out.println("==== Welcome To Bank Management System ====");
            System.out.println("1) Create Account");
            System.out.println("2) Get / View Account");
            System.out.println("3) Deposit");
            System.out.println("4) Withdraw");
            System.out.println("5) Transfer");
            System.out.println("6) Transcation History");
            System.out.println("7) Exit");

            int choice = InputUtil.getInt("Enter Your Choice 1-7 :");

            switch (choice) {
                case 1:
                    String createAccNo = InputUtil.getString("Enter Account Number: ");
                    String ownerName = InputUtil.getString("Enter Your Name: ");
                    double amount = InputUtil.getDouble("Enter Amount: ");

                    bankService.createAccount(createAccNo, ownerName, amount);
                    System.out.println("Account Created Successfully");
                    break;
                case 2:
                    String viewAccNo = InputUtil.getString("Enter Account Number: ");

                    BankAccount accountView = bankService.getAccount(viewAccNo);

                    if (accountView == null) {
                        System.out.println("Account Does Not Exists");
                        return;
                    } else {
                        System.out.println("Account Number: " + accountView.getAccountNumber());
                        System.out.println("Name: " + accountView.getAccountOwnerName());
                        System.out.println("Balance: " + accountView.getBalance());
                    }
                    break;
                case 3:
                    String depoAccNo = InputUtil.getString("Enter Account Number: ");

                    BankAccount depAccount = bankService.getAccount(depoAccNo);
                    if (depAccount == null) {
                        System.out.println("Account Does Not Exists");
                        return;
                    }

                    double depoAmount = InputUtil.getDouble("Enter Amount To Deposit: ");
                    bankService.deposit(depAccount, depoAmount);
                    System.out.println("Amount Deposited Successfully");
                    break;
                case 4:
                    String withAccNo = InputUtil.getString("Enter Account Number: ");
                    BankAccount withAccount = bankService.getAccount(withAccNo);

                    if (withAccNo == null) {
                        System.out.println("Account Does Not Exists");
                        return;
                    }
                    double withAmount = InputUtil.getDouble("Enter Amount To Withdraw: ");
                    if (bankService.withdraw(withAccount, withAmount)) {
                        System.out.println("Amount Withdrawn : " + withAmount);
                        System.out.println("Total Balance : " + withAccount.getBalance());
                    } else {
                        System.out.println("Insufficient Balance");
                    }
                    break;
                case 5:
                    String fromAccNo = InputUtil.getString("Enter Your Account Number: ");
                    BankAccount fromAccount = bankService.getAccount(fromAccNo);
                    if (fromAccount == null) {
                        System.out.println("Account Does Not Exists");
                        return;
                    }

                    String toAccNo = InputUtil.getString("Enter Recipient Account Number: ");
                    BankAccount toAccount = bankService.getAccount(toAccNo);
                    if (toAccount == null) {
                        System.out.println("Account Does Not Exists");
                        return;
                    }

                    double transferAmount = InputUtil.getDouble("Enter Amount To Transfer: ");
                    if (bankService.transfer(fromAccount, toAccount, transferAmount)) {
                        System.out.println("Transfer Successful . Your Balance: " + fromAccount.getBalance());
                    } else {
                        System.out.println("Insufficient Funds");
                    }
                    break;
                case 6:
                    String transferAccNo = InputUtil.getString("Enter Account Number: ");
                    BankAccount accountHistory = bankService.getAccount(transferAccNo);

                    if (accountHistory == null) {
                        System.out.println("No Account Available");
                        break;
                    }

                    transactionService.printHistory(accountHistory);
                    break;
                case 7:
                    System.out.println("Thank You for Using Bank Management System!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice! Please select 1-7.");

            }
        }
    }
}
