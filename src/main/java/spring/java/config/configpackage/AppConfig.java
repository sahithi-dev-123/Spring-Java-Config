package spring.java.config.configpackage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

import spring.java.config.Cartify;
import spring.java.config.Computer;
import spring.java.config.Desktop;
import spring.java.config.Laptop;

@Configuration
@ComponentScan("spring.java.config")
public class AppConfig {

	/*
	
	@Bean
	public Cartify createCart(@Autowired @Qualifier("desktop1") Computer com) {
		Cartify obj_cart= new Cartify();
		obj_cart.setCount(0);
		obj_cart.setCom(com);
		return obj_cart;
	}

	@Bean(name = {"com1", "desktop1"})   //we can have many names to a bean
	@Primary
	@Scope("prototype")
	public Desktop desktop() {          //by default the name will be same as the method name "Here 'desktop'"
		return new Desktop();
	}
	
	@Bean
	public Laptop laptop() {
	    return new Laptop();
	}
	
	*/
}
