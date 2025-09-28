package mta.aj.spring.annotation.component.taxes.main;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import mta.aj.spring.annotation.component.taxes.calculator.TaxCalculator;
import mta.aj.spring.annotation.component.taxes.calculator.factory.TaxCalculatorFactory;
import mta.aj.spring.annotation.component.taxes.calculator.factory.TaxCalculatorMode;
import mta.aj.spring.annotation.component.taxes.model.person.PersonRepository;

public class Main {

    private static Logger logger = LogManager.getLogger(Main.class);

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext(
                        "mta.aj.spring.annotation.component.taxes.model",
                                      "mta.aj.spring.annotation.component.taxes.limit",
                                      "mta.aj.spring.annotation.component.taxes.calculator");
        // we could do this instead of all three...
        //"mta.aj.spring.annotation.component.taxes");
        
        ctx.registerShutdownHook();

        logger.info("====   Starting main work   ====");
        TaxCalculatorFactory westernTaxCalculatorFactory = ctx.getBean("westernTaxCalculatorFactory", TaxCalculatorFactory.class);
        TaxCalculatorFactory handmaidTaleTaxCalculatorFactory = ctx.getBean("handmaidTaleTaxCalculatorFactory", TaxCalculatorFactory.class);

        TaxCalculator taxCalculator = westernTaxCalculatorFactory.obtainCalculator(TaxCalculatorMode.LIGHT);
//        TaxCalculator taxCalculator = handmaidTaleTaxCalculatorFactory.obtainCalculator(TaxCalculatorMode.LIGHT);

        PersonRepository personRepository = ctx.getBean("personRepository", PersonRepository.class);

        personRepository.stream().forEach( person -> {
            int taxRate = taxCalculator.calc(person);
            logger.info("{} has income of {} and needs to pay tax: {}", person.getName(), person.getIncome(), taxRate);
        });

        logger.info("==========================");
        personRepository.stream().forEach( person -> {
            int count = person.getCounterForIncomeRequests();
            logger.info("{}'s income has been requested {} times so far...", person.getName(), count);
        });

        logger.info("====   main is over...   ====");
    }
}
