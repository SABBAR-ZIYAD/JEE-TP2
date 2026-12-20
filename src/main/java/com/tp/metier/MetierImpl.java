package com.tp.metier;

import java.util.logging.Logger;
import com.tp.dao.IDao;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component("metier")
public class MetierImpl implements IMetier {


    private static final Logger LOG =  Logger.getLogger(MetierImpl.class.getName());

    private IDao dao;

    @Override
    public double calcul() {
        LOG.info("Calcul en cours...");
        return dao.getValue() * 2;
    }


    public void setDao(IDao dao) {
        LOG.info("setDao");
        this.dao = dao;
    }

    public MetierImpl(@Qualifier("dao2") IDao dao) {
        LOG.info("MetierImpl constructor");
        this.dao = dao;
    }


    @Override
    public String toString() {
        return "MetierImpl{" +
                "dao=" + dao +
                '}';
    }
}
