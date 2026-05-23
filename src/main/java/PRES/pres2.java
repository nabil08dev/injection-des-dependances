package PRES;

import DOA.IDOA;
import METIER.METIER;

import java.io.File;
import java.util.Scanner;

public class pres2  {
    public static void main(String[] args) throws Exception {
        Scanner scanner=new Scanner(new File("config.txt"));
        String doaClassName = scanner.nextLine();

        Class cDoa= Class.forName(doaClassName);
        IDOA d=(IDOA) cDoa.newInstance();

        String metierClassName = scanner.nextLine();
        Class cMetier= Class.forName(metierClassName);
        METIER metier =(METIER) cMetier.getConstructor(IDOA.class).newInstance(d);
        System.out.println("DOA calculer "+metier.calculer());

    }

}
