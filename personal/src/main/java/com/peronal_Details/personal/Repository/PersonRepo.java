package com.peronal_Details.personal.Repository;

import com.peronal_Details.personal.Model.PersonalEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface PersonRepo extends JpaRepository<PersonalEntity, Integer> {
    List<PersonalEntity> getDetailsByName(String name);

}
