import java.util.ArrayList;

public class Banking {


    public static void main(String[] args) {

         ArrayList<Integer> transactions = new ArrayList<>();
         transactions.add(50000);
         transactions.add(-20000);
         transactions.add(-10000);
         transactions.add(30000);
         transactions.add(-5000);


        String accountName = "John Smith";
        int accountBalance = 100000;
        int totalDeposit = 0;
        int totalWithdrawal = 0;


        System.out.println("TRANSACTION HISTORY");
        for(int i = 0; i < transactions.size(); i++){
            int transaction = transactions.get(i);
            processTransaction(transaction);
            
            if(transaction > 0){
                System.out.println(transaction);
                totalDeposit += transaction;
            }
            else if (transaction < 0){
                System.out.println(transaction);
                totalWithdrawal += transaction;
            }
            
            //or i guess
            // if(String.valueOf(transaction).contains("-")){
            //     System.out.println("Withdrawal");
            // }
        }

        System.out.println("========== ACCOUNT STATEMENT ==========");
        System.out.println("Account name: " + accountName);
        System.out.println("Opening Balance: " + accountBalance);
        
        
        // System.out.println("Withdrawal: ");
        // System.out.println("Deposit: ");
        // System.out.println("Withdrawal: ");

        System.out.println("---------------------------------------");

        System.out.println("Total Deposit: " + totalDeposit);
        System.out.println("Total withdrawals: " + totalWithdrawal);
        System.out.println("Closing Balance: " + (totalDeposit + totalWithdrawal));

        System.out.println("=======================================");
    }
    static void processTransaction(int amount){

        if(amount < 0){
                System.out.print("Withdrawal: ");
            }
            else if(amount > 0){
                System.out.print("Deposit: ");
            } else{
                System.out.println("Invalid amount");
            }
    }
}
