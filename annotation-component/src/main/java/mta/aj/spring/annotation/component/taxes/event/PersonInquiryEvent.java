package mta.aj.spring.annotation.component.taxes.event;


import org.springframework.context.ApplicationEvent;

public class PersonInquiryEvent extends ApplicationEvent {

    private int personId;

    public PersonInquiryEvent(Object source, int personId) {
        super(source);
        this.personId = personId;
    }

    public int getPersonId() {
        return personId;
    }
}
