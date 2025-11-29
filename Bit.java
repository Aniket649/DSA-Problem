
import java.util.*;
//get bit manupulation

public class Bit{
	/*public static void main(String [] args){
		int n=5;
		
		int pos=3;
		
		int bitMask=1<<pos;
		
		if((bitMask & n)==0){
			System.out.println("bit is one");
		}else{
			System.out.println("bit is  zero");
		}
	}
}*///set of bit manupulation

/*public static void main(String[]args){
	int n=5;
	int pos =1;
	int bitMask=1<<pos;
	
	int newNummber = bitMask |n;
	System.out.println(newNumeber);
}
}
*/
//clear bit 
  /*public static void main(String[]args){
	int n=5;
	int pos =2;
	int bitMask=1<<pos;
	int notBitMask=~(bitMask);
	
	int newNumber =notBitMask & n;
	System.out.println(newNumber);
}
}*/

//update bit Manupulation

public static void main(String[]args){
	Scanner sc= new Scanner (System.in);
	int oper = sc.nextInt();
	
	int n=5;
	int pos=1;
	
	int bitMask=1<<pos;
	
	if(oper==1) {
		
		int newNumber=bitMask|n;
		
		System.out.println(newNumber);
	}
	
	else{
		
		int newBitMask = ~(bitMask);
		int newNumber = newBitMask & n;
		System.out.println(newNumber);
	}
}
}




