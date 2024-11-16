package com.urbemunda.entity;

import com.fasterxml.jackson.annotation.JsonFormat;

import javax.persistence.*;
import java.util.*;

@Entity
@Table(name = "user")
public class User{

    // Entità
    @Id
    @Column(name = "id")
    @SequenceGenerator( name = "user_sequence", sequenceName = "user_sequence", allocationSize = 1 )
    @GeneratedValue ( strategy = GenerationType.SEQUENCE, generator = "user_sequence" )
    private Long id;

    @Column(name = "cf", columnDefinition = "CHAR(16)")
    private String cf;           //String = varchar

    @Column(name = "name", columnDefinition = "VARCHAR(30)")
    private String name;

    @Column(name = "surname", columnDefinition = "VARCHAR(30)")
    private String surname;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @Column(name = "birth", columnDefinition = "DATETIME(0)")
    private Date birth;

    @Column(name = "email", columnDefinition = "VARCHAR(50)")
    private String email;

    @Column(name = "password", columnDefinition = "VARCHAR(100)")
    private String password;

    @Column(name = "admin", columnDefinition = "BIT")
    private boolean admin;     // boolean = bit not null


    // Relazione 1:N fra Utente e Segnalazione
    @OneToMany(targetEntity = Report.class, cascade = CascadeType.ALL, mappedBy = "user")
    private List<Report> reportList;


    // Costruttore
    public User() { }

    // Costruttore senza il parametro admin che viene settato di default a false, usato per la creazione di nuovi utenti non admin
    public User(String cf, String name, String surname, String email, Date birth, String password) {
        this.cf = cf;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.birth = birth;
        this.password = password;
    }

    // Costruttore parametrizzato
    public User(String cf, String name, String surname, String email, Date birth, String password, boolean admin) {
        this.cf = cf;
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.birth = birth;
        this.password = password;
        this.admin = admin;
        this.reportList = new ArrayList<>();
    }

    // Getter e Setter
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getCf() {
        return cf;
    }
    public void setCf(String cf) {
        this.cf = cf;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getSurname() {
        return surname;
    }
    public void setSurname(String surname) {
        this.surname = surname;
    }
    public Date getBirth() {
        return birth;
    }
    public void setBirth(Date birth) {
        this.birth = birth;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public String getPassword() {return password;}
    public boolean isAdmin() {
        return admin;
    }
    public void setAdmin(boolean admin) {
        this.admin = admin;
    }
    public List<Report> getReportList() {
        return reportList;
    }
    public void setReportList(List<Report> reportList) {
        this.reportList = reportList;
    }

}
