package mta.aj.spring.annotation.configuration.tax.main;


import mta.aj.spring.annotation.configuration.tax.calculator.TaxLimit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import mta.aj.spring.annotation.configuration.tax.conf.TaxConfiguration;
import mta.aj.spring.annotation.configuration.tax.model.Person;
import mta.aj.spring.annotation.configuration.tax.calculator.TaxCalculator;

import java.util.Map;

public class Main {

    private static Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(TaxConfiguration.class);
        ctx.registerShutdownHook();

        logger.info("====   Starting main work   ====");

        TaxLimit higherTaxRate = ctx.getBean("higherTaxRate", TaxLimit.class);
        logger.info("Higher tax rate is set to: {} with percent: {}", higherTaxRate.getLowerBoundIncome(), higherTaxRate.getTaxPercent());

        // is this a bean ???
        //TaxLimit lowerTaxRate = ctx.getBean("lowerTaxRate", TaxLimit.class);

        TaxCalculator calculator = ctx.getBean("taxes-calc", TaxCalculator.class);
        Map<String, Person> personMap = ctx.getBean("personMap", Map.class);

        personMap.forEach( (name, person) -> {
            int taxRate = calculator.calc(person);
            logger.info("{} has income of {} and needs to pay tax: {}", name, person.getIncome(), taxRate);
        });

        logger.info("==========================");
        personMap.forEach( (name, person) -> {
            int count = person.getCounterForIncomeRequests();
            logger.info("{}'s income has been requested {} times so far...", name, count);
        });

        logger.info("====   main is over...   ====");
    }
}
