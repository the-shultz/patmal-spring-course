package mta.aj.spring.annotation.component.taxes.conf;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.*;
import mta.aj.spring.annotation.component.taxes.model.Person;
import mta.aj.spring.annotation.component.taxes.model.person.Menash;
import mta.aj.spring.annotation.component.taxes.model.person.Simcha;
import mta.aj.spring.annotation.component.taxes.model.person.Tikva;

import java.util.HashMap;
import java.util.Map;

@Configuration
@ComponentScan("mta.aj.spring.annotation.component.taxes.model.person")

public class PersonsConfiguration {

    @Autowired
    private Tikva tikva;

    @Autowired
    private Menash menash;

    @Autowired
    private Simcha simcha;

    @Bean
    public Map<String, Person> personMap() {
        Map<String, Person> persons = new HashMap<>();
        persons.put("menash", menash);
        persons.put("tikva", tikva);
        persons.put("simcha", simcha);
        return persons;
    }

}
