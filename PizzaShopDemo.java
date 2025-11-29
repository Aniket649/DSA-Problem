/*class PizzaShop {
	
	
	private String size;
	private String topping;
	
	public PizzaShop(){
		this.size="small";
		this.topping="cheess";
		System.out.println("default pizza is created:"+size+"with"+topping);
	}
	
	public PizzaShop(String size){
		this.size=size;
		this.topping="panner";
		System.out.println("Pizzai is created:"+this.size+"with"+topping);
	}
	
	public PizzaShop(String size,String topping){
		this.size= size;
		this.topping="cheess1";
		System.out.println("Pizza is created:"+this.size+"with"+topping);
	}
	
	//mehtod overloading
	
	public void preparePizza(){
		System.out.println("Pizza is made:"+size+"with"+topping);
	}
	public void preparePizza(String size){
		System.out.println("Pizza is make:"+size+"with"+topping);
		
	}
	public void preparePizza(String size,String topping){
		System.out.println("Pizza is creaded:"+size+"with"+topping);
	}
}
	
	public class PizzaShopDemo{
		
	
	public static void main(String[] args) {
		
		PizzaShop p1= new PizzaShop();
		PizzaShop p2= new PizzaShop("Large");
		PizzaShop p3= new PizzaShop("small","Banana");
		
		 p1.preparePizza();
		 p2.preparePizza("Smmoth");
	     p3.preparePizza("difficult","Panapple");
	}
} -->*/

class PizzaShop{
	
	private String size;
	private String topping;
	
	//constructer overloading
	
	public PizzaShop(){
		this.size= "small";
		this.topping= "cheese";
		System.out.println("default pizza is created"+size+"with"+topping);
	}
	public PizzaShop(String size){
		this.size= size;
		this.topping="Stobari";
		System.out.println("default pizza is created"+this.size+"with"+topping);
}
public PizzaShop(String size,String topping){
		this.size= size;
		this.topping="Stobari";
		System.out.println("default pizza is created"+this.size+"with"+topping);
}

//method overlpading

public void preparePizza(){
	System.out.println("default pizza is created"+size+"with"+topping);
}

public void preparePizza(String size){
	System.out.println("default pizza is created"+size+"with"+topping);
}

public void preparePizza(String size ,String topping){
	System.out.println("default pizza is created"+size+"with"+topping);
}
}
public class PizzaShopdemo{
	public static void main(String []args){
		PizzaShop p1= new PizzaShop();
		PizzaShop p2= new PizzaShop("large");
		PizzaShop p3= new PizzaShop("banana","juise");
		
		p1.preparePizza();
		p2.preparePizza("small");
		p3.preparePizza("Badam Shake","small");
		
}
	}


