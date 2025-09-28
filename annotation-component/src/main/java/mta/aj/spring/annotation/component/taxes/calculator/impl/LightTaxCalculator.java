package mta.aj.spring.annotation.component.taxes.calculator.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.limit.repository.impl.LightTaxLimitRepository;

@Component
@Scope(value="prototype")
public class LightTaxCalculator extends AbstractTaxCalculator {

    @Autowired
    public LightTaxCalculator(LightTaxLimitRepository lightTaxLimitRepository) {
        super(lightTaxLimitRepository);
    }
}
