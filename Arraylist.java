import java.util.ArrayList;
import java.util.Collections;


class Arraylist {
	public static void main(String[] args) {
		
		ArrayList<Integer>list = new ArrayList<Integer>();
		ArrayList<String>list2= new ArrayList<String>();
		ArrayList<Boolean>list3=new ArrayList<Boolean>();
		
		//add elements
		list.add(1);
		list.add(3);
		list.add(4);
		list.add(5);
		System.out.println(list);
		
		// to get an element
		int element = list.get(0);
		System.out.println(element);
		
		// add element in between
		
		list.add(1,2);
		System.out.println(list);
		
		//set element
		list.set(0,0);
		System.out.println(list);
		
		//delete element
		list.remove(0);
		System.out.println(list);
		
		//size of list
		int size = list.size();
		System.out.println(size);
		
		//Loop on list
		for(int i=0; i<list.size(); i++){
			System.out.println(list.get(i) +" ");
	}
	
	System.out.println();
	
	//sorting the list
	
	list.add(0);
	Collections.sort(list);
	System.out.println(list);
	}
}
import java.util.Arraylist;
import java.util.*;

public class ArrayList{
	public static void main(String[]args){

	ArrayList<Integer>list= new ArrayList<Integer>();
	ArrayList<Boolean>list1= new ArrayList<Boolean>();
	ArrayList<String>list2= new ArrayList<String>();

	//add element in index
	list.add(1);
	list.add(2);
	list.add(3);
	list.add(4);
	list.add(5);
	list.add(6);
     System.out.println(list);


	//set element
	list.set(2,9);
	System.out.println(list);

	}
}