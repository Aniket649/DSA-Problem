
     import java.util.*;
     class HashMap{
	
	
	
	public static void main(String[] args) {
		//country(key),population(value)
		HashMap<String, Integer> map = new HashMap<>();
		
		//Insertion
		
		map.put("India",120);
		map.put("china",30);
		map.put("us",150);
		
		System.out.println(map);
		
		
		//Search 
		if(map.containsKey("China")) {
		System.out.println("key is present in the map");
	      }else{
			  System.out.println("Key is not presentin the map");
		  }
	
		
	}
}
