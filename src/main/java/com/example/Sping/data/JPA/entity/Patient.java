package com.example.Sping.data.JPA.entity;

import com.example.Sping.data.JPA.entity.type.BloodType;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@Getter
@Setter
//@Table(
//        uniqueConstraints = {
//                @UniqueConstraint(name = "patient_date_name",columnNames = {"name","dob"})
//        },
//        indexes = {
//                @Index(name = "patient_all_details", columnList = "name, dob")
//        }
//)

@ToString
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false,length = 40)
    private String name;

    private LocalDate dob;

    private String gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "blood_type", length = 20)
    private BloodType bloodType;
}
