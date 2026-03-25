package programs;

public  abstract class Account {
 private int accno;
 private String accType;
 private double accBalance;
 public Account(int accno,String accType,double accBalance)
 {
	 this.accno=accno;
	 this.accType=accType;
	 this.accBalance=accBalance;
	 
 }
 public void getAccount() {
	 System.out.println(accno+" "+accType+" "+accBalance);
 }
}
