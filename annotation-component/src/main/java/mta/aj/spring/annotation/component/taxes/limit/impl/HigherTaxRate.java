package mta.aj.spring.annotation.component.taxes.limit.impl;

import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.limit.TaxLimit;

@Component
public class HigherTaxRate extends TaxLimit {

    public HigherTaxRate() {
        super(20000, 30);
    }
}
