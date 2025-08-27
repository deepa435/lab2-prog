package lab2.java;

public class Car {
	 private String brand;
	    private String model;
	    private double price;
	    private double mileage;
	    private String ownerName;
	    
	    private static int totalCars;
	    private static String showroomName = "SuperCars"; 
	    
	    public Car(String b, String m, double p, double mil)
	    {
	     brand=b;
	     model=m;
	     this.price=p;
	     this.mileage=mil;
	     ownerName = "Not Assigned";
	     totalCars++;
	    }
	    
	    public Car(String b, String m, double p, double mil, String owner)
	    {
	    	brand=b;
		     model=m;
		     this.price=p;
		     this.mileage=mil;
		     ownerName = owner;
		     totalCars++;
		    }

	public String getOwnerName() {
			return ownerName;
		}

		public void setOwnerName(String ownerName) {
			this.ownerName = ownerName;
		}
	public void displayDetails() {
		   System.out.println("Brand: " +brand);
	        System.out.println("Model: " +model);
	        System.out.println("Price: " +this.price);
	        System.out.println("Mileage: " +mileage);
	        System.out.println("Owner: " + ownerName);
	        System.out.println("_________________");
	}
	public void updatePrice(double newPrice)
	{
        price = newPrice;
    }
	 public static void showTotalCars()
	 {
	        System.out.println("Total Cars: " + totalCars);
	  }
	 
	 public static void showShowroomName() 
	 {
	        System.out.println("Showroom: " + showroomName);
	 }
	

	
	
	
	
	
	
	
	
	
	
	public static void main(String[] args) {
		

	}

}
