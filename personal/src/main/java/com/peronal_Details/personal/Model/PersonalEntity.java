package com.peronal_Details.personal.Model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "personal_details")
public class PersonalEntity {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    int personId;

    @Column(name = "name")
    String name;

    @Column(name = "age")
    int age;

    @Column(name= "address")
    String addresss;

    @Column(name="phone")
    String phone;
}
