package mta.aj.spring.annotation.configuration.tax.calculator;

import mta.aj.spring.annotation.configuration.tax.model.Person;

public interface TaxCalculator {

    int calc(Person person);

}
