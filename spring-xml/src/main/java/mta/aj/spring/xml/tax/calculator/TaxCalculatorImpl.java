package mta.aj.spring.xml.tax.calculator;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import mta.aj.spring.xml.tax.model.Person;

import java.util.*;

public class TaxCalculatorImpl implements TaxCalculator {

    private static Logger logger = LogManager.getLogger(TaxCalculatorImpl.class);
    private List<TaxLimit> taxLimits;

    public TaxCalculatorImpl() {
        taxLimits = new ArrayList<>();
        taxLimits.add(new TaxLimit(10000, 20));
        taxLimits.add(new TaxLimit(20000, 30));
    }

    public TaxCalculatorImpl(TaxLimit lower, TaxLimit upper) {
        taxLimits = new ArrayList<>();
        taxLimits.add(lower);
        taxLimits.add(upper);
    }

    public TaxCalculatorImpl(List<TaxLimit> taxLimits) {
        this.taxLimits = taxLimits;
    }

    public int calc(final Person person) {
        int personIncome = person.getIncome();

        logger.info("Calculating tax information for person id [{}]. Income: {}", person.getId(), personIncome);
        TaxLimit taxLimit = taxLimits
                .stream()
                .filter(taxLimits -> taxLimits.getLowerBoundIncome() < personIncome)
                .findFirst()
                .orElseGet(() -> new TaxLimit(0, 0));

        logger.debug("Person tax is matching the next tax limit: " + taxLimit);
        return (taxLimit.getTaxPercent() * personIncome) / 100;
    }
}
