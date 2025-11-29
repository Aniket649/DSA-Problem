
// import java.util.HashSet;
// import java.util.Iterator;
//  public class Hashsing{

// 	public static void main(String[] args) {
// 		HashSet<Integer> set =new HashSet<>();

// 		//Add
// 		set.add(1);
// 		set.add(2);
// 		set.add(3);
// 		set.add(1);

// 		//size
// 		System.out.println("size of set is : "	+set.size());

// 		//search
// 		if (set.contains(1)){

// 			System.out.println("present");

// 		}
// 		if(!set.contains(6)){
// 			System.out.println("absent");
// 		}

// 		//Delete all elament
// 		set.remove(1);
// 		if(!set.contains(1)){
// 			System.out.println("absent");
// 		}

// 		//print
// 		System.out.println(set);

// 		//Iteration - Hashset does not have an order

// 		set.add(0);
// 		Iterator it = set.iterator();
// 		while(it.hasNext()){
// 			System.out.print(it.next() +", ");
// 		}

// 	System.out.println();

// 	//is empty
// 	if(!set.isEmpty()){
// 		System.out.println("set is not empty");
// 	       }
//         }       
// 	}

import java.util.Hashset;
import java.Iterator;

public class Hashsing {

	public static void main(Srring[]args){

		HashSet<integer> set= new HashSet<>();

		// add element 
		set.add(1);
		set.add(2);
		set.add(3);
		set.add(4);

		//size
		System.out.println("set of size: " + set.size());

		//search
		if(set.contain(1)){
			System.out.println("Present");

		}
		if(!set.contain(7)){
			System.out.println("Absent");

		}

		//Delete element
		set.remove(1);
		if(!set.contain(1)){
			System.out.println("Absent");

		}
		//print
		System.out.println();

		//
 //Iterator = new Iterator are dose not HashSet
      set.add(0);
	  Iterator = it.set iterator();
	  while(it.hasNext()){
		System.out.println(it.Next()+ ",");
	 }
	 
	 System.out.println("It is hashset: ");
	 

	 //element is empty
	 if(!set.isEmpty()){
		System.out.println("it is not empty");
	 }

	}
}
