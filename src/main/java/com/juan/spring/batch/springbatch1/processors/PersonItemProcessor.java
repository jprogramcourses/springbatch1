package com.juan.spring.batch.springbatch1.processors;

import com.juan.spring.batch.springbatch1.model.PersonDTO;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.batch.infrastructure.item.ItemProcessor;

@Slf4j
public class PersonItemProcessor implements ItemProcessor<PersonDTO, PersonDTO> {

    @Override
    public @Nullable PersonDTO process(PersonDTO personDTO) throws Exception {
        log.info("Inicio process Person");

        final String name = personDTO.getFirstName().toUpperCase();
        final String lastname = personDTO.getLastname().toUpperCase();

        final PersonDTO transformedPerson = new PersonDTO(name, lastname);

        log.info("Converting ({}) into ({})", personDTO, transformedPerson);

        return transformedPerson;
    }
}
