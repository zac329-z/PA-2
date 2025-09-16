//Concrete subclass Savings extends BankAccount to model a Bank Account that is also a savings account
public class Savings extends BankAccount{
    //Data member
    private double YearlyInterestRate;
    /*Constructor with three parameters
     * 2 (owner, balance) are inherited from superclass
     * @param owner = initial value for owner
     * @param balance = initial value for balance
     * @param yInterestrate = initial value for YearlyInterestRate
     */
    public Savings(String owner, double balance, double yInterestRate){
        super(owner, balance);
        YearlyInterestRate = yInterestRate;
    }
    /*Constructor with 4 parameters
     * 3 (number,owner, balance) are inherited from superclass
     * @param number = initial value for number
     * @param owner = initial value for owner
     * @param balance = initial value for balance
     * @param yInterestrate = initial value for YearlyInterestRate
     */
    public Savings(long number, String owner, double balance, double yInterestRate) throws BadFormatException{
        super(number,owner,balance);
        YearlyInterestRate = yInterestRate;
    }
    /*Accessor for YearlyInterestRate
     * @return value of the YearlyInterestRate
     */
    public double getYearlyInterest(){
        return YearlyInterestRate;
    }
    /*Mutator for balance
     * Adds 1/12 of the value of YearlyInterestRate to balance
     * @return value of the interest added
     */
    public double applyMonthlyInterest(){
        double interest = ((YearlyInterestRate/12)/100)*balance;
        balance+=interest;
        return interest;
    }
    /*Mutator for YearlyInterestRate
     * @param y = value of YearlyInterestRate
     */
    public void setYearlyInterest(double y){
        YearlyInterestRate = y;
    }
     /*Accessor for the Savings attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return super.toString()+System.out.printf("\t%-10.2f",YearlyInterestRate);
    }
    /*Accessor for the Savings attributes
     * @return formatted string with the object attributes for the saved file
    */
    public String fileString(){
        
        String s = super.fileString();
        return "Savings,"+s+System.out.printf(",%.2f",YearlyInterestRate);
    }
}
