package mta.aj.spring.annotation.component.taxes.calculator.factory.impl;

import jakarta.annotation.Resource;
import mta.aj.spring.annotation.component.taxes.calculator.TaxCalculator;
import mta.aj.spring.annotation.component.taxes.calculator.factory.TaxCalculatorFactory;
import mta.aj.spring.annotation.component.taxes.calculator.factory.TaxCalculatorMode;
import mta.aj.spring.annotation.component.taxes.calculator.impl.ExpertTaxCalculator;
import mta.aj.spring.annotation.component.taxes.calculator.impl.LightTaxCalculator;


public abstract class AbstractTaxCalculatorFactory implements TaxCalculatorFactory {

    @Resource
    protected LightTaxCalculator lightTaxCalculator;

    @Resource
    protected ExpertTaxCalculator expertTaxCalculator;

    @Override
    public TaxCalculator obtainCalculator(TaxCalculatorMode mode) {
        switch (mode) {
            case FULL:
                return expertTaxCalculator;
            case LIGHT:
                return lightTaxCalculator;
            default:
                throw new UnsupportedOperationException("Error ! no matching calculator for " + mode);
        }
    }

}
