package mta.aj.spring.annotation.component.taxes.model.person.instance;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.model.Gender;
import mta.aj.spring.annotation.component.taxes.model.Status;
import mta.aj.spring.annotation.component.taxes.model.person.Person;

@Component
public class Tikva extends Person {

    @Value("${tikva.age}")
    private int age;

    @Value("${tikva.gender}")
    private Gender gender;

    @Value("${tikva.status}")
    private Status status;

    @Value("${tikva.income}")
    private int income;

    public Tikva() {
        super(2, "tikva");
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
