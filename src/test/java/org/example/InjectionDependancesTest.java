package org.example;

import org.example.dao.DaoImpl;
import org.example.dao.IDao;
import org.example.metier.IMetier;
import org.example.metier.MetierImpl;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;

class InjectionDependancesTest {

    @Test
    void testInjectionStatique() {
        IDao dao = new DaoImpl();
        IMetier metier = new MetierImpl(dao);
        assertEquals(20.0, metier.calcul());
    }

    @Test
    void testInjectionDynamique() throws Exception {
        Class<?> cDao = Class.forName("org.example.dao.DaoImpl");
        IDao dao = (IDao) cDao.getDeclaredConstructor().newInstance();

        Class<?> cMetier = Class.forName("org.example.metier.MetierImpl");
        IMetier metier = (IMetier) cMetier.getDeclaredConstructor(IDao.class).newInstance(dao);

        assertEquals(20.0, metier.calcul());
    }

    @Test
    void testInjectionSpringXml() {
        try (ClassPathXmlApplicationContext context =
                     new ClassPathXmlApplicationContext("applicationContext.xml")) {
            IMetier metier = context.getBean("metier", IMetier.class);
            assertEquals(20.0, metier.calcul());
        }
    }

    @Test
    void testInjectionSpringAnnotations() {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {
            IMetier metier = context.getBean("metier", IMetier.class);
            assertEquals(20.0, metier.calcul());
        }
    }
}
