package spring.java.config;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import spring.java.config.Computer;

@Component("com1")
@Scope("prototype")
public class Desktop implements Computer {
	
	

	public Desktop() {
		System.out.println("Desktop created");
	}

	@Override
	public void addToCart() {
		// TODO Auto-generated method stub
		System.out.println("Desktop Added to cart");
	}

}
