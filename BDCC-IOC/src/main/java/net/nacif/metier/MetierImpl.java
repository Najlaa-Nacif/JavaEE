package net.nacif.metier;

import net.nacif.dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@Service("metier")


public class MetierImpl implements IMetier {

private IDao dao  ;// couplage faible
    /*
     * Pour injecter dans l'attribu dao
     * Un objet d'une classe qui implemente l'interface IDO
     * Au mement de l'instantion
     */

    public MetierImpl(@Qualifier("d2")IDao dao) {
        this.dao = dao;
    }


    @Override
    public double calcule() {
        double t = dao.getData();
        double res = t*12*Math.PI/2*Math.cos(t);
        return res;
    }
/*
  * Pour injecter dans l'attribu dao
  * Un objet d'une classe qui implemente l'interface IDO
  * Apres l'intantiation
*/
    public void setDao(IDao dao) {
        this.dao = dao;
    }
}
