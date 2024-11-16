package com.urbemunda.entity;

import javax.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cluster")
public class Cluster {

  // Entità
  @Id
  @Column(name = "id")
  @SequenceGenerator( name = "cluster_sequence", sequenceName = "cluster_sequence", allocationSize = 1 )
  @GeneratedValue ( strategy = GenerationType.SEQUENCE, generator = "cluster_sequence" )
  private Long id;

  @Column(name = "latitude")
  private double latitude;

  @Column(name = "longitude")
  private double longitude;

  @Column(name = "state")
  private boolean state;


  // Relazione 1:N fra Utente e Segnalazione
  @OneToMany( targetEntity = Report.class, cascade = CascadeType.ALL, mappedBy = "cluster")
  private List<Report> reportList;


  // Costruttore
  public Cluster() {
  }

  // Costruttore parametrizzato
  public Cluster (double latitude, double longitude) {
    this.latitude = latitude;
    this.longitude = longitude;
    this.reportList = new ArrayList<>();
  }

  // Getter e Setter
  public Long getId() {
    return id;
  }
  public void setId(Long id) {
    this.id = id;
  }

  public double getLatitude() {
    return latitude;
  }
  public void setLatitude(double latitude) {
    this.latitude = latitude;
  }

  public double getLongitude() {
    return longitude;
  }
  public void setLongitude(double longitude) {
    this.longitude = longitude;
  }

  public boolean isState() {return state;}
  public void setState(boolean state) {this.state = state;}

  public List<Report> getReportList() { return reportList; }
  public void setReportList(List<Report> reportList) { this.reportList = reportList; }

}

