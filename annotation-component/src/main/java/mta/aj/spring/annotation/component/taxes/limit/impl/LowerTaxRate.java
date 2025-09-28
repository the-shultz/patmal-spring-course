package mta.aj.spring.annotation.component.taxes.limit.impl;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.limit.TaxLimit;

@Component
public class LowerTaxRate extends TaxLimit {

    @Value("${lower.taxlimit.bound.income}")
    private int incomeBound;

    @Value("${lower.taxlimit.bound.percent}")
    private int percent;

    @PostConstruct
    public void init() {
        setBoundedIncome(incomeBound);
        setTaxPercent(percent);
    }

}
