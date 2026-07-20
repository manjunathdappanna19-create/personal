package com.peronal_Details.personal.Controller;

import com.peronal_Details.personal.Model.PersonalEntity;
import com.peronal_Details.personal.Service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/person")
public class PersonController {
    @Autowired
    PersonService personService;

    @GetMapping
    public List<PersonalEntity> getEmpDetails(){
        return personService.getAllDetails();

    }

    @GetMapping("/id/{id}")
    public ResponseEntity<PersonalEntity> getPersonDetailsById(@PathVariable int id){
        PersonalEntity personalDetails = personService.getDetailsByid(id).
                orElseThrow(() -> new IllegalArgumentException("Person not found with ID: " + id));
        return ResponseEntity.ok(personalDetails);
    }

    @PostMapping
    public ResponseEntity<PersonalEntity> saveEmpDetails(@RequestBody PersonalEntity personalEntity){
        PersonalEntity per = (PersonalEntity) personService.savePersonalDetails(personalEntity);
        return ResponseEntity.ok(per);

    }


}
