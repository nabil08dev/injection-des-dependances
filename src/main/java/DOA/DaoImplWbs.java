package DOA;

import METIER.METIERImpl;

public class DaoImplWbs implements IDOA {
    @Override
     public  double getData(){
        System.out.println("version web service");
        double temp = 6;
        return  temp;
    };
}
