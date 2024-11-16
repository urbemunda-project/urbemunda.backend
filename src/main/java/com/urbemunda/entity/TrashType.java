package com.urbemunda.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trashType")
public class TrashType {

    // Entità
    @Id
    @Column(name = "id")
    @SequenceGenerator( name = "type_sequence", sequenceName = "type_sequence", allocationSize = 1 )
    @GeneratedValue ( strategy = GenerationType.SEQUENCE, generator = "type_sequence" )
    private Long id;

    @Column(name = "type")
    private String type;


    // Relazione 1:N fra Tipologia rifiuto e Segnalazione
    @OneToMany(targetEntity = Report.class, cascade = CascadeType.ALL, mappedBy = "trashType")
    private List<Report> reportList;


    // Costruttore
    public TrashType() {
    }

    // Costruttore parametrizzato
    public TrashType(String type) {
        this.type = type;
        this.reportList = new ArrayList<>();
    }

    // Getter e setter
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }
    public void setType(String type) {
        this.type = type;
    }

    public List<Report> getReportList() {
        return reportList;
    }
    public void setReportList(List<Report> reportList) {
        this.reportList = reportList;
    }

}