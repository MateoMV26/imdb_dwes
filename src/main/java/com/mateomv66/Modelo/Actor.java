package com.mateomv66.Modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "actors")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString

public class Actor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    @Column(name = "first_name", length = 100)
    private String first_name;

    @Column(name = "last_name", length = 100)
    private String last_name;

    @Enumerated(EnumType.STRING)
    @Column(name = "gender",    length = 1)
    private Gender gender;
}
