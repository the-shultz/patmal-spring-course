package mta.aj.spring.annotation.component.taxes.limit.impl;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.limit.TaxLimit;

@Component
public class MiddleTaxRate extends TaxLimit {

    @Value("${middle.taxlimit.bound.income}")
    private int incomeBound;

    @Value("${middle.taxlimit.bound.percent}")
    private int percent;

    @PostConstruct
    public void init() {
        setBoundedIncome(incomeBound);
        setTaxPercent(percent);
    }
}
