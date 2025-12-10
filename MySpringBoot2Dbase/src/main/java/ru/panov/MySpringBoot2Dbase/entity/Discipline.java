package ru.panov.MySpringBoot2Dbase.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
@Table(name = "DISCIPLINES")
public class Discipline {
    @Id
    @JsonProperty("id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @JsonProperty("name")
    @Column(name = "name", nullable = false)
    private String name;

    @JsonProperty("code")
    @Column(name = "code")
    private String code;

    @JsonProperty("description")
    @Column(name = "description")
    private String description;

    @JsonProperty("semester")
    @Column(name = "semester")
    private Integer semester;

    @JsonProperty("credits")
    @Column(name = "credits")
    private Integer credits;
}