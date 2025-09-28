package mta.aj.spring.annotation.component.taxes.model.person.instance;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.model.Gender;
import mta.aj.spring.annotation.component.taxes.model.Status;
import mta.aj.spring.annotation.component.taxes.model.person.Person;

@Component
public class Menash extends Person {

    @Value("${menash.age}")
    private int age;

    @Value("${menash.gender}")
    private Gender gender;

    @Value("${menash.status}")
    private Status status;

    @Value("${menash.income}")
    private int income;

    public Menash() {
        super(1, "menash");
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
