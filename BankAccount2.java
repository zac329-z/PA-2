import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*Abstract class BankAccount to model entity Bank Account */

public abstract class BankAccount{
    //Data members
    private long number;
    private String owner;
    protected double balance;
    private static long nextNumber = 1111111111;
    /*
     * Constructor with 2 parameters
     * @param owner initial value for owner
     * @param balance initial value for balance
     * number gets set to nextNumber
     * nextNumber increments 1 higher
     */
    public BankAccount(String owner, double balance){
        this.owner = owner;
        this.balance = balance;
        number = nextNumber;
        nextNumber++;
    }
    /*
     * Constructor with 3 parameters
     * @param number initial value for number
     * @param owner initial value for owner
     * @param balance initial value for balance
     * nextNumber increments 1 higher
     */
    public BankAccount(long number, String owner, double balance) throws BadFormatException{
        String regex = "1111111111";
        Pattern num = Pattern.compile(regex);

        try{
            if(!(""+number).matches(regex))
            {
                throw new BadFormatException("Invalid account number ( "+number+" ), must have 10 digits");
            }
            this.owner = owner;
            this.number = number;
            this.balance = balance;
            nextNumber++;
        }catch(BadFormatException e){
            
        }
        
    }
    /*Accessor for the number
     * @return value of the number
     */
    public long getNumber(){
        return number;
    }
    /*Accessor for the owner
     * @return value of the owner
     */
    public String getOwner(){
        return owner;
    }
    /*Acessor for the balance
     * @return value of the balance
     */
    public double getBalance(){
        return balance;
    }
    /*Mutator for the number
     * @param n = value of the number
     */
    public void setNumber(long n){
        number = n;
    }
    /*Mutator for the number
     * @param o = value of the owner
     */
    public void setOwner(String o){
        owner = o;
    }
    /*Mutator for the balance
     * @param amount is added to the total balance
     */
    public void deposit(double amount){
        balance+=amount;
    }
    /*Mutator for the balance
     * @param amount is subtracted from the total balance, if total balance is greater than amount
     * @return true if amount was subtracted, else false
    */
    public boolean withdraw(double amount) throws IllegalTransactionException{
        if(amount<balance){
            balance-=amount;
            return true;
        }
        else{
            throw new IllegalTransactionException("Withdrawal failed. Not enough credit in the account.");
        }
    }
    /*Accessor for the BankAccount attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return String.format("%-10d\t%-30s\t$%-10.2f",number, owner, balance);
    }

    public String fileString(){
        return String.format("10%d,%s,%.2f",number, owner, balance);
    }



}