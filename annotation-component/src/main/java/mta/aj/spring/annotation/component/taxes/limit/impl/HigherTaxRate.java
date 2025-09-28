package mta.aj.spring.annotation.component.taxes.limit.impl;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.limit.TaxLimit;

@Component
public class HigherTaxRate extends TaxLimit {

    @Value("${upper.taxlimit.bound.income}")
    private int incomeBound;

    @Value("${upper.taxlimit.bound.percent}")
    private int percent;

    @PostConstruct
    public void init() {
        setBoundedIncome(incomeBound);
        setTaxPercent(percent);
    }
}
