package mta.aj.spring.annotation.component.taxes.model.person.instance;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import mta.aj.spring.annotation.component.taxes.model.person.Person;

@Component
public class Menash extends Person {

    private MenashInformation menashInfo;

    public Menash(MenashInformation menashInfo) {
        super(1, "menash");
        this.menashInfo = menashInfo;
    }

    @PostConstruct
    public void init() {
        this.setIncome(menashInfo.getIncome());
        this.setAge(menashInfo.getAge());
        this.setGender(menashInfo.getGender());
        this.setStatus(menashInfo.getStatus());
        super.init();
    }
}
