package mta.aj.spring.annotation.component.taxes.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;
import mta.aj.spring.annotation.component.taxes.CountBeansBeanFactoryPostProcessor;

@Configuration
@PropertySource({
        "classpath:persons.properties",
        "classpath:taxrates.properties",
        "classpath:tax-calculator.properties"})
public class SpringConfigFile {

    @Bean
    public static PropertySourcesPlaceholderConfigurer configurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }

    @Bean
    public static CountBeansBeanFactoryPostProcessor countBeansBeanFactoryPostProcessor() {
        return new CountBeansBeanFactoryPostProcessor();
    }
}