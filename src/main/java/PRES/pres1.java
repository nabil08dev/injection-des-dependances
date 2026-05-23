package PRES;

import DOA.DAOImpl;
import METIER.METIERImpl;

public class pres1
{
    public static void main(String[] args) {
        DAOImpl d= new DAOImpl();
        METIERImpl metier = new METIERImpl();
        metier.setDoa(d);
        System.out.println("METIER calculer"+metier.calculer());
    }
}
