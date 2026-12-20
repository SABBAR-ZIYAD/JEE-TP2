package com.tp.dao;


import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component("dao")
public class DaoImpl implements  IDao {

    private static final Logger LOGGER = Logger.getLogger(DaoImpl.class.getName());


    @Override
    public double getValue() {
        LOGGER.info("Retour de la valeur 100.0");
        return 100;
    }
}
