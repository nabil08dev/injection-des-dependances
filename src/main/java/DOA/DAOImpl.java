package DOA;

public class DAOImpl implements IDOA{

    @Override
    public double getData() {
        System.out.println("version base de donnee");
        double temp = 36;
        return  temp;
    }
}
