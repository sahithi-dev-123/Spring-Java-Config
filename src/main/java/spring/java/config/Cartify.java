package spring.java.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import spring.java.config.Computer;

@Component
public class Cartify {
	
	@Value("0")
	private int count;
	
	@Autowired
	@Qualifier("com1")
	private Computer com;
	
	public Cartify()
	{
		System.out.println("Cart created");
	}
	
	public Cartify(int count)
	{
		this.count=count;
		System.out.println("Cart created with count");
	}
	
	public int getCount() {
		return count;
	}

	public void setCount(int count) {
		this.count = count;
	}
	
	public Computer getCom() {
		return com;
	}

	public void setCom(Computer com) {
		this.com = com;
	}

	public void add()
	{
		com.addToCart();
		System.out.println("Added to Cart");
	}

}
