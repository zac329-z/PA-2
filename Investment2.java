//Concrete subclass Investment extends BankAccount to model a Bank Account that is also an investment account
public class Investment extends BankAccount{
    //Data member
    private String type;
    /*Constructor with three parameters
     * 2 (owner, balance) are inherited from superclass
     * @param owner = initial value for owner
     * @param balance = initial value for balance
     * @param type = initial value for type
     */
    public Investment(String owner, double balance, String type) throws BadFormatException{
        super(owner, balance);
        this.type = type;
    }
    /*Constructor with 4 parameters
     * 3 (number,owner, balance) are inherited from superclass
     * @param number = initial value for number
     * @param owner = initial value for owner
     * @param balance = initial value for balance
     * @param yInterestrate = initial value for YearlyInterestRate
     */
    public Investment(long number, String owner, double balance, String type)throws BadFormatException{
        super(number, owner, balance);
        if(!(type.equals("Growth")||type.equals("Property")||type.equals("Shares"))){
            throw new BadFormatException("Bad Investment type: \""+type+"\", should be [Property|Growth|Shares]");
        }
        this.type = type;
    }
    /*Accessor for type
     * @return value of the type
     */
    public String getType(String type){
        return type;
    }
    /*Mutator for type
     * @param type = value for type
     */
    public void setType(String type) throws BadFormatException{
        if(!(type.equals("Growth")||type.equals("Property")||type.equals("Shares"))){
            throw new BadFormatException("Bad Investment type: \""+type+"\", should be [Property|Growth|Shares]");
        }
        this.type=type;
    }
    /*Mutator for balance
     * if risk>=0.5, increases balance by 5%
     * else, decrease balance by 2%
     * @param risk accepts the risk input
     * @return value of amount blance changed
     */
    public double getProfitOrLoss(double risk){
        double change;
        if(risk>=0.5){
            change = balance/100*5;
        }
        else{
            change = balance/100*2*(-1);
        }
        balance+=change;
        return change;
    }
     /*Accessor for the Investment attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        return super.toString()+System.out.printf("%-10s",type);
    }
    /*Accessor for the Investment attributes
     * @return formatted string with the object attributes for the saved file
    */
     public String fileString(){
        return "Investment,"+super.fileString()+System.out.printf(",%s",type);
    }

}
