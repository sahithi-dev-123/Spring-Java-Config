package spring.java.config;

import java.beans.ConstructorProperties;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("lap")   //name of the bean
@Primary
public class Laptop implements Computer {
	
	private int laptopId;
	private String Name;
	
	public Laptop()
	{
		System.out.println("Laptop created");
	}
	
	public Laptop(int laptopId)
	{
		this.laptopId=laptopId;
		System.out.println("Laptop created with an Id");
	}
	
	@ConstructorProperties({"laptopId", "Name"})
	public Laptop(int laptopId, String Name) {
		System.out.println("Laptop Constructor Invoked");
		this.laptopId = laptopId;
		this.Name = Name;
	}

	public int getLaptopId() {
		return this.laptopId;
	}

	public void setLaptopId(int laptopId) {
		this.laptopId = laptopId;
	}

	public String getName() {
		return this.Name;
	}

	public void setName(String Name) {
		this.Name = Name;
	}

	@Override
	public void addToCart()
	{
		System.out.println("Laptop Added to Cart");
	}

}