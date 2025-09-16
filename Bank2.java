//imported files
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
//Concrete class Bank models a bank that contains Bank Accounts
public class Bank {
    //Data members
    private BankAccount[] accounts;
    private int count;
    /*
     * Constructor with 2 parameters
     * accounts is always set to length 50
     * count is always set to 0
     */
    public Bank(){
        accounts = new BankAccount[50];
        count = 0;
    }
    public Bank(String fileName){
        accounts = new BankAccount[50];
        count = 0;
        read(fileName);
    }
    /*
     * private mutator for the file
     * updates file to match seatMap
     * @param fileName input file
     */
    private void read(String fileName)throws BadFormatException{
        try{
            Scanner readFile = new Scanner(new File(fileName));
            int i=0;
            while(readFile.hasNextLine()){
                String line = readFile.nextLine();
                String[] bData = line.split(",");
                if(bData[0].equals("Checking")){
                    accounts[i] = new Checking(Long.parseLong(bData[1]),bData[2],Double.parseDouble(bData[3]));
                }
                else if(bData[0].equals("Savings")){
                    accounts[i] = new Savings(Long.parseLong(bData[1]),bData[2],Double.parseDouble(bData[3]),Double.parseDouble(bData[4]));
                }
                else if(bData[0].equals("Investment")){
                    accounts[i] = new Investment(Long.parseLong(bData[1]),bData[2],Double.parseDouble(bData[3]),bData[4]);
                }
                i++;
            }
            count = i;
        }catch (FileNotFoundException e){
            System.out.println("Error: File not found");
        }
    }
    /*
     * Mutator for file
     * @param fileName name of file to be updated
     */
    public void save(String fileName){
       try{
        PrintWriter write = new PrintWriter(new File(fileName));
            for(BankAccount ba:accounts){
            write.print(ba.fileString());
            write.print("\n");
            }
        write.close();

    }catch(FileNotFoundException e){
        System.out.println("Cannot write to the file "+fileName);
    }
    }
    /*Accessor for count
     * @return value of the count
     */
    public int size(){
        return count;
    }
    /*Mutator for accounts
     * @param ba = value of new account added to the array
     */
    public void add(BankAccount ba){
        accounts[count]=ba;
        count++;
    }
    /*Accessor for BankAccounts in account
     * @return value of BankAccount with matching number
     * otherwise @return null
     */
    public BankAccount find(long number){
        for(BankAccount ba:accounts){
            if(ba.getNumber()==number){
                return ba;
            }
        }
        return null;
    }
    /*Mutator for accounts
     * @param number = number of BankAccount that is removed
     * @return BankAccount removed
     * otherwise @return null
     */
    public BankAccount remove(long number){
        int k=55;
        BankAccount ba=null;
        for(int i=0;i<count;i++){
            if(accounts[i].getNumber()==number){
                k=i;
                ba=accounts[i];
                break;
            }            
        }
        if(k==55)return null;
        else{
            for(int i=k;i<count+1;i++){
                accounts[i]=accounts[i+1];
            }
        }
        return ba;
    }
    /*Mutator for accounts
     * sorts accounts by number
     */
    public void sort(){
        for (int i=1; i<count; i++) {
     //Insert element i in the sorted sub-list
     double currentVal = accounts[i].getBalance();
     int j = i;
     while (j>0 && currentVal<(accounts[j - 1]).getBalance()){
       // Shift element (j-1) into element (j)
       accounts[j] = accounts[j - 1];
       j--;
 	}
 	// Insert currentVal at position j
 	accounts[j] = accounts[i];
     }
    }
    /*Accessor for the Bank attributes
     * @return formatted string with the object attributes
     */
    public String toString(){
        String fin = String.format("%-10s\t%-10s\t%-30s\t%-10s\t%-10s\n","Type","Number", "Owner", "Balance","Interest/Type");
        for(int i=0;i<count;i++){
            
            if(accounts[i] instanceof Checking){
            fin+=String.format("%-10s\t","Checking");
            fin+=accounts[i].toString();
            fin+="\n";
            }
            if(accounts[i] instanceof Savings){
                fin+=String.format("%-10s\t","Savings");
            fin+=accounts[i].toString();
            fin+="\n";
            }
            if(accounts[i] instanceof Investment){
                fin+=String.format("%-10s\t","Investment");
            fin+=accounts[i].toString();
            fin+="\n";
            }
        }
        return fin;
    }
}
