package mta.aj.spring.xml.tax.processor;

import mta.aj.spring.xml.tax.model.Person;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.config.BeanPostProcessor;
import org.springframework.lang.Nullable;

import java.util.HashSet;
import java.util.Set;

public class PersonMapBeansPostProcessor implements BeanPostProcessor {

    private static Logger logger = LogManager.getLogger(PersonMapBeansPostProcessor.class);
    private Set<Integer> knownPersonIds;

    public PersonMapBeansPostProcessor() {
        knownPersonIds = new HashSet<>();
    }

    @Nullable
    @Override
    public Object postProcessAfterInitialization(Object bean, String beanName) throws BeansException {

        if (bean instanceof Person) {

            int personId = ((Person)bean).getId();
            logger.info("Bean post processor: Processing person ID {}..", personId);
            if (knownPersonIds.contains(personId)) {
                logger.error("Bean post processor: person ID {} already exists !", personId);
                throw new BeansException("Duplicate person ID: " + personId) {
                    @Override
                    public String getMessage() {
                        return "Person with ID " + personId + " already exists in the context.";
                    }
                };
            } else {
                knownPersonIds.add(personId);
                logger.info("Bean post processor: Accepting person ID {}.. so far encountered {} persons", personId, knownPersonIds.size());
            }
        }

        return bean;
    }
}
