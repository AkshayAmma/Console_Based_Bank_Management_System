package Bank_Management_System.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.HashMap;
import java.util.Map;

import Bank_Management_System.Model.BankAccount;

public class FileUtil {
    private static final String FILE_NAME="bank_accounts.dat";

    public static void saveAccounts(Map<String,BankAccount> accounts)
    {
        try(ObjectOutputStream oos=new ObjectOutputStream(new FileOutputStream(FILE_NAME)))
        {
            oos.writeObject(accounts);
        }catch(IOException e){
            System.out.println("Error Saving Accounts: "+e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String,BankAccount> loadAccounts()
    {
        File file=new File(FILE_NAME);
        if(!file.exists()) return new HashMap<>();

        try(ObjectInputStream ois=new ObjectInputStream(new FileInputStream(FILE_NAME)))
        {
            return (Map<String,BankAccount>) ois.readObject();
        }catch(IOException | ClassNotFoundException e){
            System.out.println("Error Loading Accounts: "+e.getMessage());
            return new HashMap<>();
        }
    }
}
