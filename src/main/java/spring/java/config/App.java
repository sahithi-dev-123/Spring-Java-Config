package spring.java.config;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import spring.java.config.configpackage.AppConfig;

public class App {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Cartify cart = context.getBean(Cartify.class);
		cart.add();
		
		//Desktop dt=context.getBean(Desktop.class);
		
		Desktop dt=context.getBean("com1", Desktop.class); //by default, the name is method name(desktop)
		dt.addToCart();
		
	}

}
