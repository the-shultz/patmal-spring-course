package mta.aj.spring.annotation.component.taxes.calculator.factory.impl;

import org.springframework.stereotype.Component;

@Component
public class HandmaidTaleTaxCalculatorFactory extends AbstractTaxCalculatorFactory {

    protected HandmaidTaleTaxCalculatorFactory() {
        super(0);
    }
}
