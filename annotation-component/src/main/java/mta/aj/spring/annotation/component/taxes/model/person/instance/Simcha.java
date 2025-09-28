package mta.aj.spring.annotation.component.taxes.model.person.instance;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.model.Gender;
import mta.aj.spring.annotation.component.taxes.model.Status;
import mta.aj.spring.annotation.component.taxes.model.person.Person;

@Component
public class Simcha extends Person {

    @Value("${simcha.age}")
    private int age;

    @Value("${simcha.gender}")
    private Gender gender;

    @Value("${simcha.status}")
    private Status status;

    @Value("${simcha.income}")
    private int income;

    public Simcha() {
        super(3, "simcha");
    }

    @PostConstruct
    public void init() {
        this.setIncome(income);
        this.setAge(age);
        this.setGender(gender);
        this.setStatus(status);
        super.init();
    }

}
