package mta.aj.spring.annotation.component.taxes.model.person;

import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.model.Counter;
import mta.aj.spring.annotation.component.taxes.model.Gender;
import mta.aj.spring.annotation.component.taxes.model.Person;
import mta.aj.spring.annotation.component.taxes.model.Status;

@Component
public class Simcha extends Person {

    public Simcha() {
        super(3, 40000);
        this.setAge(25);
        this.setGender(Gender.FEMALE);
        this.setStatus(Status.SINGLE);
        this.setCounter(new Counter());
    }

}
