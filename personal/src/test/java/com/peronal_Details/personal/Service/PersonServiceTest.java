package com.peronal_Details.personal.Service;


import com.peronal_Details.personal.Model.PersonalEntity;
import com.peronal_Details.personal.Repository.PersonRepo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class PersonServiceTest {
    @Mock
    PersonRepo personRepo;

    @InjectMocks
    PersonService personService;

    PersonalEntity personEntity;

    @BeforeEach
    void setUp() {
        personEntity = new PersonalEntity();
        personEntity.setPersonId(1);
        personEntity.setAge(30);
        personEntity.setAddresss("123 Main St");
        personEntity.setPhone("123-456-7890");

    }

    @Test
    void getDetailsByidTest(){
        when(personRepo.findById(1)).thenReturn(Optional.of(personEntity));

        Optional<PersonalEntity> reslt= personService.getDetailsByid(1);

        assertTrue(reslt.isPresent());
        assertEquals(30,personEntity.getAge());
        verify(personRepo,times(1)).findById(1);



    }

    @Test
    void savepersonTest(){
        PersonalEntity err = new PersonalEntity();
        err.setName("Suresh");
        assertThrows(IllegalArgumentException.class, ()-> personService.savePersonalDetails(err));
        verify(personRepo,never()).save(err);
    }

}
