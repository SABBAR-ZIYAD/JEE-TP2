package com.tp.dao;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component("dao2")
public class DaoImpl2 implements IDao {

    private static final Logger LOGGER = Logger.getLogger(DaoImpl2.class.getName());


    @Override
    public double getValue() {
        LOGGER.info("Retour de la valeur 150.0");
        return 150.0;
    }


    @Override
    public String toString() {
        return "DaoImpl2{}";
    }
}
