package com.tp;


import com.tp.metier.IMetier;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import java.util.logging.Logger;

public class PresentationXML {

    private static final Logger LOGGER = Logger.getLogger(PresentationXML.class.getName());

    static {
        LOGGER.info("Initialisation de la classe PresentationXML");
    }

    public static void main(String[] args) {


        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        IMetier metier = (IMetier) context.getBean("metier");
        LOGGER.info(metier.toString());

    }
}
