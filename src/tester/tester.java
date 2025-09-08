package tester;
import java.util.Scanner;

import com.bank.core.BankAccount;
import com.bank.core.SavingAccount;

public class tester{
public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	int choice;
	int i = 0;
	BankAccount[] accounts = new SavingAccount[5];
	do
	{
		
		System.out.println("---------MENU--------- \n1. Create New Account \n2. Deposit "
				+ "\n3. Withdraw \n4. Show Details \n5. Exit");
		System.out.println("Enter Choice : ");
		choice = sc.nextInt();
		switch(choice) {
		case 1: {
		         System.out.println("enter the account id, custname, balance, phoneno");
		         BankAccount acc = new SavingAccount(sc.nextInt(),sc.next(),sc.nextDouble(),sc.nextInt());
		         accounts[i]=acc;
		         i++;
			break;}
		case 2:{ System.out.println("enter the account number: ");
		int ac = sc.nextInt();
		for(int j =0; j < i; j++) {
			if(accounts[j].accno == ac) {
				System.out.println("enter the ammount to deposit: ");
				accounts[j].deposit(sc.nextDouble());
				System.out.println("ammount deposited successfully");
				System.out.println(accounts[j].getBalance());
				}
			else System.out.println("account not found!");
		}
		break;}
		case 3: 
			break;
		case 4: 
			break;
		}
	}while(choice != 5);
	
	sc.close();
}
}