package mta.aj.spring.annotation.component.taxes.calculator.factory;


import mta.aj.spring.annotation.component.taxes.calculator.TaxCalculator;

public interface TaxCalculatorFactory {
    TaxCalculator obtainCalculator(TaxCalculatorMode mode);
}
