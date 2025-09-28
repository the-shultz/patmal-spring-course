package mta.aj.spring.annotation.component.taxes.calculator;


import mta.aj.spring.annotation.component.taxes.model.person.Person;

public interface TaxCalculator {

    int calc(Person person);

}
