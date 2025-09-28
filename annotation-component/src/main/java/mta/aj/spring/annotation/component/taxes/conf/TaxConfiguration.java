package mta.aj.spring.annotation.component.taxes.conf;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import mta.aj.spring.annotation.component.taxes.CountBeansBeanFactoryPostProcessor;
import mta.aj.spring.annotation.component.taxes.calculator.TaxCalculator;
import mta.aj.spring.annotation.component.taxes.calculator.TaxCalculatorFactory;
import mta.aj.spring.annotation.component.taxes.calculator.TaxLimit;
import mta.aj.spring.annotation.component.taxes.model.PersonMapBeansPostProcessor;

import java.util.Collections;
import java.util.List;

@Configuration
@Import({TaxRateConfiguration.class})
@ComponentScan("mta.aj.spring.annotation.component.taxes.model")
public class TaxConfiguration {

    @Autowired
    @Qualifier("middleTaxRate")
    private TaxLimit lowRate;

    @Bean(name="taxes-calc-light")
    public TaxCalculator taxCalculatorSmall() {
        return TaxCalculatorFactory.obtainFactory(1000).obtainCalculator(Collections.singletonList(lowRate));
    }

    @Bean(name="taxes-calc-expert")
    public TaxCalculator taxCalculatorBig(List<TaxLimit> taxLimits) {
        return TaxCalculatorFactory.obtainFactory(1000).obtainCalculator(taxLimits);
    }

    @Bean
    public PersonMapBeansPostProcessor personMapBeansPostProcessor() {
        return new PersonMapBeansPostProcessor();
    }


    @Bean
    public static CountBeansBeanFactoryPostProcessor countBeansBeanFactoryPostProcessor() {
        return new CountBeansBeanFactoryPostProcessor();
    }
}
