package com.peronal_Details.personal.Service;

import com.peronal_Details.personal.Model.PersonalEntity;
import com.peronal_Details.personal.Repository.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PersonService {

    @Autowired
    PersonRepo personRepo;

    public List<PersonalEntity> getAllDetails(){
        return personRepo.findAll();
    }


}
