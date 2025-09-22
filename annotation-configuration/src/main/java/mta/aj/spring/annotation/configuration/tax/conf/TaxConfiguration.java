package mta.aj.spring.annotation.configuration.tax.conf;

import mta.aj.spring.annotation.configuration.tax.CountBeansBeanFactoryPostProcessor;
import mta.aj.spring.annotation.configuration.tax.calculator.TaxCalculator;
import mta.aj.spring.annotation.configuration.tax.calculator.TaxCalculatorImpl;
import mta.aj.spring.annotation.configuration.tax.calculator.TaxLimit;
import mta.aj.spring.annotation.configuration.tax.model.PersonMapBeansPostProcessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;

import java.util.*;

@Configuration
@Import({PersonsConfiguration.class, TaxRateConfiguration.class})
public class TaxConfiguration {

    @Autowired
    @Qualifier("low")
    private TaxLimit lowRate;

    @Bean(name="taxes-calc-light")
    public TaxCalculator taxCalculatorSmall() {
        return new TaxCalculatorImpl(Collections.singletonList(lowRate));
    }

    @Bean(name="taxes-calc-expert")
    public TaxCalculator taxCalculatorBig(List<TaxLimit> taxLimits) {
        return new TaxCalculatorImpl(taxLimits);
    }

    @Bean
    public PersonMapBeansPostProcessor personMapBeansPostProcessor() {
        return new PersonMapBeansPostProcessor();
    }

    //@Bean
    public CountBeansBeanFactoryPostProcessor countBeansBeanFactoryPostProcessor() {
        return new CountBeansBeanFactoryPostProcessor();
    }

    /*
    If you try to uncomment the above bean definition, you will get an exception that its root cause is that the lowRate member is null and has not been injected yet.

    This is because BeanFactoryPostProcessor instances are created and invoked very early in the context lifecycle, before any other beans are created and injected.
    Therefore, avoid defining BeanFactoryPostProcessor beans in the same configuration class where you have other beans that rely on dependency injection.
    Instead, define them in a separate configuration class to ensure they are created and invoked at the appropriate time in the context lifecycle.

    This is the full chat explanation from copilot:
    The key to understanding this issue lies in Spring's initialization order and how BeanFactoryPostProcessor affects it.

    Normal Bean Initialization Order (without BeanFactoryPostProcessor) When the CountBeansBeanFactoryPostProcessor is commented out:

        Spring processes @Configuration classes
        Spring instantiates beans in dependency order
        TaxRateConfiguration beans (including "low") are created first
        TaxConfiguration is instantiated and its @Autowired fields are injected
        taxCalculatorSmall() is called, finding the lowRate field already populated

    What Changes with BeanFactoryPostProcessor When CountBeansBeanFactoryPostProcessor is active:

        Spring processes @Configuration classes
        All BeanFactoryPostProcessor beans are detected and instantiated first
        To create the post-processor, Spring instantiates TaxConfiguration (its container)
        At this point, TaxConfiguration is instantiated before field injection occurs
        The post-processor's postProcessBeanFactory() method runs
        Only after all post-processors run does Spring finish bean instantiation and dependency injection
        By then, it's too late - taxCalculatorSmall() has already been called with lowRate as null

    The issue is that Spring creates @Configuration classes early to access bean definitions and post-processors, but may not inject their dependencies until later.
    Method parameter injection works because the dependencies are resolved when the method is actually invoked to create the bean.

    * */

}
