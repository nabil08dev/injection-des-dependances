package METIER;

import DOA.IDOA;

public class METIERImpl implements METIER {

    private IDOA doa;
    public METIERImpl(IDOA doa) {
        this.doa = doa;
    };

    public METIERImpl() {
    }

    @Override
    public double calculer() {
        double t = doa.getData() ;
        double res = 1000* Math.cos((t*Math.PI/180));
        return res;
    }

    public void setDoa(IDOA doa) {
        this.doa = doa;
    }
}
