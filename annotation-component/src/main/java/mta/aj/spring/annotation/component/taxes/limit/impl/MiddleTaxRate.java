package mta.aj.spring.annotation.component.taxes.limit.impl;

import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.limit.TaxLimit;

@Component
public class MiddleTaxRate extends TaxLimit {

    public MiddleTaxRate() {
        super(15000, 25);
    }
}
