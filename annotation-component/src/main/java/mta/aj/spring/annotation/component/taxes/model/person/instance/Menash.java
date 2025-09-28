package mta.aj.spring.annotation.component.taxes.model.person.instance;

import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.model.Gender;
import mta.aj.spring.annotation.component.taxes.model.Status;
import mta.aj.spring.annotation.component.taxes.model.person.Person;

@Component
public class Menash extends Person {

    public Menash() {
        super(1, "menash", 4000);
        this.setAge(25);
        this.setGender(Gender.FEMALE);
        this.setStatus(Status.SINGLE);
    }

}
