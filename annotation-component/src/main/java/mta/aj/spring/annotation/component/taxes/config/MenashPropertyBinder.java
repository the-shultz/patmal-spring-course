package mta.aj.spring.annotation.component.taxes.config;

import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.context.EnvironmentAware;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.model.Gender;
import mta.aj.spring.annotation.component.taxes.model.Status;
import mta.aj.spring.annotation.component.taxes.model.person.instance.MenashInformation;

@Component
public class MenashPropertyBinder implements BeanPostProcessor, EnvironmentAware {

    private Environment environment;

    @Override
    public void setEnvironment(Environment environment) {
        this.environment = environment;
    }

    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {
        if (bean instanceof MenashInformation menashInfo) {
            // Set all properties from the environment
            menashInfo.setAge(Integer.parseInt(environment.getProperty("menash.age")));
            menashInfo.setGender(Gender.valueOf(environment.getProperty("menash.gender")));
            menashInfo.setStatus(Status.valueOf(environment.getProperty("menash.status")));
            menashInfo.setIncome(Integer.parseInt(environment.getProperty("menash.income")));
        }
        return bean;
    }
}
