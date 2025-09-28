package mta.aj.spring.annotation.component.taxes.limit.impl;

import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.limit.TaxLimit;

@Component
public class LowerTaxRate extends TaxLimit {

    public LowerTaxRate() {
        super(10000, 20);
    }

}
