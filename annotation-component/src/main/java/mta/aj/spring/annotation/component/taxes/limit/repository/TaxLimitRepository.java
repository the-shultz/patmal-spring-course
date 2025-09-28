package mta.aj.spring.annotation.component.taxes.limit.repository;

import mta.aj.spring.annotation.component.taxes.limit.TaxLimit;

import java.util.stream.Stream;

public interface TaxLimitRepository {
    int size();
    Stream<TaxLimit> stream();
}
