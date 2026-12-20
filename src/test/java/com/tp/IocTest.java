package com.tp;

import com.tp.metier.IMetier;
import org.junit.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.Assert.assertEquals;

public class IocTest {
    @Test
    public void selectsQualifiedDao() {
        try (var context = new AnnotationConfigApplicationContext(App.class)) {
            assertEquals(300.0, context.getBean(IMetier.class).calcul(), 0.001);
        }
    }
}
