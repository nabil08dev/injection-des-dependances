package PRES;

import METIER.METIER;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class pressSpringXMl {
    public static void main(String[] args) {
        ApplicationContext springContext = new ClassPathXmlApplicationContext("config.xml");
        METIER metier = (METIER) springContext.getBean("metier");
        System.out.println("metier = " + metier.calculer());
    }
}
