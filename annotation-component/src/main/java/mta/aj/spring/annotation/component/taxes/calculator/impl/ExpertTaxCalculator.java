package mta.aj.spring.annotation.component.taxes.calculator.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.limit.repository.impl.FullTaxLimitRepository;

@Component
@Scope(value="prototype")
public class ExpertTaxCalculator extends AbstractTaxCalculator {

    @Autowired
    public ExpertTaxCalculator(FullTaxLimitRepository fullTaxLimitRepository) {
        super(fullTaxLimitRepository);
    }
}
