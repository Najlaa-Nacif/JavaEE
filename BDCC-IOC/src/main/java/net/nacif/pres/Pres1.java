package net.nacif.pres;

import net.nacif.dao.DaoImpl;
import net.nacif.ext.DaoImplV2;
import net.nacif.metier.MetierImpl;

public class Pres1 {
    public static void main(String[] args) {
        DaoImplV2 d = new DaoImplV2();
        MetierImpl metier = new MetierImpl(d);
       // metier.setDao(d);
        System.out.printf("Res = " + metier.calcule());
    }
}
