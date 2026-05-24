package PRES;

import METIER.METIER;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class pressSpringAnnotation {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext("DOA","METIER");
        METIER  metier = (METIER) applicationContext.getBean(METIER.class);
        System.out.println("metier = " + metier.calculer());
    }
}
