package com.urbemunda.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "trashSize")
public class TrashSize {

  // Entità
  @Id
  @Column(name = "id")
  @SequenceGenerator( name = "size_sequence", sequenceName = "size_sequence", allocationSize = 1 )
  @GeneratedValue ( strategy = GenerationType.SEQUENCE, generator = "size_sequence" )
  private Long id;

  @Column(name = "size")
  private String size;


  // Relazione 1:N fra Dimensione rifiuto e Segnalazione
  @OneToMany( targetEntity = Report.class, cascade = CascadeType.ALL, mappedBy = "trashSize")
  private List<Report> reportList;


  // Costruttore
  public TrashSize() {
  }

  // Costruttore parametrizzato
  public TrashSize(String size) {
    this.size = size;
    this.reportList = new ArrayList<>();
  }

  // Getter e Setter
  public String getSize() {
    return size;
  }
  public void setSize(String size) {
    this.size = size;
  }

  public Long getId() {
    return id;
  }
  public void setId(Long id) {
    this.id = id;
  }

  public List<Report> getReportList() {
    return reportList;
  }
  public void setReportList(List<Report> reportList) {
    this.reportList = reportList;
  }

}