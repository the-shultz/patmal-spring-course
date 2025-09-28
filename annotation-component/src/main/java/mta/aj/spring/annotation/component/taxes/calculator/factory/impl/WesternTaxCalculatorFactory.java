package mta.aj.spring.annotation.component.taxes.calculator.factory.impl;

import org.springframework.stereotype.Component;

@Component
public class WesternTaxCalculatorFactory extends AbstractTaxCalculatorFactory {

    private WesternTaxCalculatorFactory() {
        super(1000);
    }

}
