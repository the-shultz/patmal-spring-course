package mta.aj.spring.annotation.component.taxes.model.person.instance;

import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.model.Gender;
import mta.aj.spring.annotation.component.taxes.model.person.Person;
import mta.aj.spring.annotation.component.taxes.model.Status;

@Component
public class Simcha extends Person {

        public Simcha() {
        super(3,  "simcha",40000);
        this.setAge(25);
        this.setGender(Gender.FEMALE);
        this.setStatus(Status.SINGLE);
        }
}
