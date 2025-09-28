package mta.aj.spring.annotation.component.taxes.model.person;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.Resource;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Repository;

import java.util.Set;
import java.util.stream.Stream;

@Repository
public class PersonRepository {

    private static Logger logger = LogManager.getLogger(PersonRepository.class);

    @Resource
    private Set<Person> persons;
    
    @PostConstruct
    void init() {
        if (persons == null || persons.size() == 0) {
            logger.error("Error on persons repository ! It seems that there are no defined persons");
        }
    }

    public Stream<Person> stream() {
        return persons.stream();
    }
}
