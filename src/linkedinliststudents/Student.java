package linkedinliststudents;

public class Student {
	
	private double gpa;  
	private String name;  
	private String address;  
	
	Student(double gpa,String name,String address)
	{  

		this.gpa=gpa;		  
		
	    //** Make sure there are no nulls */
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Must have a value in Name.");
        }
		this.name=name;  
		
		   //** Make sure there are no nulls */
        if (address == null || address.trim().isEmpty()) {
            throw new IllegalArgumentException("Must have a value in address.");
        }
		this.address=address;  
	}
	
	  public String getName() {
	        return name;
	    }

	    public String getAddress() {
	        return address;
	    }
	    
	    public Double getGPA() {
	    	return gpa;
	    }

}
