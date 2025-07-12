package mta.aj.spring.xml.tax.calculator;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import mta.aj.spring.xml.tax.model.Person;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanNameAware;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import java.util.*;

public class TaxCalculatorImpl implements TaxCalculator, BeanNameAware, ApplicationContextAware {

    private static Logger logger = LogManager.getLogger(TaxCalculatorImpl.class);
    private List<TaxLimit> taxLimits;
    private String beanName;
    private ApplicationContext applicationContext;
    private int electionDiscount;

    public TaxCalculatorImpl(List<TaxLimit> taxLimits) {
        this.taxLimits = taxLimits;
    }

    @PostConstruct
    public void init() {

        int totalPersons = applicationContext.getBeanNamesForType(Person.class).length;
        logger.info("Total persons in the application context: {}", totalPersons);

        if (taxLimits.size() > 1 && Math.random() > 0.5 ) {
            electionDiscount = 100;
        } else {
            electionDiscount = 0;
        }
        logger.info("Init of Tax calculator. Discount is set to {}", electionDiscount);
    }

    public int calc(final Person person) {

        if (person.getAge() < 18 ) {
            logger.warn("Not calculating taxes for minors...");
            return 0;
        }

        int personIncome = person.getIncome();

        logger.info("bean [{}]: Calculating tax information for person id [{}]. Income: {}", beanName, person.getId(), personIncome);
        TaxLimit taxLimit = taxLimits
                .stream()
                .filter(taxLimits -> taxLimits.getLowerBoundIncome() < personIncome)
                .findFirst()
                .orElseGet(() -> new TaxLimit(0, 0));

        logger.debug("Person tax is matching the next tax limit: " + taxLimit);
        int taxDeduction = (taxLimit.getTaxPercent() * personIncome) / 100;

        logger.debug("Person tax is set to {}", taxDeduction);
        if (electionDiscount > 0 && taxDeduction > electionDiscount) {
            taxDeduction -= electionDiscount;
            logger.info("It's your lucky day ! due to election promise another {} were deduced from your taxes !", electionDiscount);
        }

        logger.info("final tax is {}", taxDeduction);
        return taxDeduction;
    }

    @Override
    public void setBeanName(String beanName) {
        this.beanName = beanName;
    }

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    @PreDestroy
    public void destroy() {
        System.out.println("destroying tax calculator...");
    }
}
