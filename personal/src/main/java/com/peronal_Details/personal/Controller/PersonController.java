package com.peronal_Details.personal.Controller;

import com.peronal_Details.personal.Model.PersonalEntity;
import com.peronal_Details.personal.Service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/person")
public class PersonController {
    @Autowired
    PersonService personService;

    @GetMapping
    public List<PersonalEntity> getEmpDetails(){
        return personService.getAllDetails();

    }

}
