//Concrete subclass Checking extends BankAccount to model a Bank Account that is also a checking account
public class Checking extends BankAccount{
    /*Constructor with two parameters
     * 2 (owner, balance) are inherited from superclass
     * @param owner = initial value for owner
     * @param balance = initial value for balance
     */
    public Checking(String owner, double balance){
        super(owner,balance);
    }
    /*Constructor with three parameters
     * 3 (number,owner, balance) are inherited from superclass
     * @param number = initial value for number
     * @param owner = initial value for owner
     * @param balance = initial value for balance
     */
    public Checking(long number, String owner, double balance) throws BadFormatException{
            super(number,owner,balance);
    }
    /*Accessor for the Checking attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return super.toString();
    }
    /*Accessor for the Checking attributes
     * @return formatted string with the object attributes for the saved file
    */
    public String fileString(){
        String s = "Checking,";
        s+=super.fileString();
        return s;
    }
}
