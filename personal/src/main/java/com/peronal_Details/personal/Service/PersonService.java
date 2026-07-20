package com.peronal_Details.personal.Service;

import com.peronal_Details.personal.Model.PersonalEntity;
import com.peronal_Details.personal.Repository.PersonRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PersonService {

    @Autowired
    PersonRepo personRepo;

    public List<PersonalEntity> getAllDetails(){
        return personRepo.findAll();
    }

    public Optional<PersonalEntity> getDetailsByid(int personId) {
        return personRepo.findById(personId);

    }

    public PersonalEntity savePersonalDetails(PersonalEntity personalDet) {
        if (! (personalDet.getName() == null) || (personalDet.getAge()==0) || (personalDet.getAddresss() == null)){
            throw new IllegalArgumentException("Bad data");

        }
        return personRepo.save(personalDet);


    }

}
