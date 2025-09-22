package mta.aj.spring.annotation.configuration.tax.conf;

import mta.aj.spring.annotation.configuration.tax.CountBeansBeanFactoryPostProcessor;
import mta.aj.spring.annotation.configuration.tax.calculator.TaxCalculator;
import mta.aj.spring.annotation.configuration.tax.calculator.TaxCalculatorImpl;
import mta.aj.spring.annotation.configuration.tax.calculator.TaxLimit;
import mta.aj.spring.annotation.configuration.tax.model.Gender;
import mta.aj.spring.annotation.configuration.tax.model.Person;
import mta.aj.spring.annotation.configuration.tax.model.Status;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Configuration
@Import(PersonsConfiguration.class)
public class TaxConfiguration {

    public TaxLimit lowerTaxRate() {
        return new TaxLimit(10000, 20);
    }

    @Bean
    public TaxLimit higherTaxRate() {
        return new TaxLimit(20000, 30);
    }

    @Bean
    public TaxLimit middleTaxRate() {
        return new TaxLimit(15000, 25);
    }

    @Bean
    public List<TaxLimit> taxLimits() {
        List<TaxLimit> taxLimits = new ArrayList<>();
        taxLimits.add(lowerTaxRate());
        taxLimits.add(middleTaxRate());
        taxLimits.add(higherTaxRate());
        return taxLimits;
    }

    @Bean(name="taxes-calc")
    public TaxCalculator taxCalculator() {
        return new TaxCalculatorImpl(taxLimits());
    }

    @Bean
    public CountBeansBeanFactoryPostProcessor countBeansBeanFactoryPostProcessor() {
        return new CountBeansBeanFactoryPostProcessor();
    }

}
