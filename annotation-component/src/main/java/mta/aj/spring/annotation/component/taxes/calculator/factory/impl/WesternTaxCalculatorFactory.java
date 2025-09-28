package mta.aj.spring.annotation.component.taxes.calculator.factory.impl;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class WesternTaxCalculatorFactory extends AbstractTaxCalculatorFactory {

    @Value("${westren.calc.boost}")
    private int femaleBoost;

    @PostConstruct
    private void init() {
        lightTaxCalculator.setBoost(femaleBoost);
        expertTaxCalculator.setBoost(femaleBoost);
    }
}