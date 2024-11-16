package com.urbemunda.entity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "report")
public class Report {

  // Entità
  @Id
  @Column(name = "reportId")
  @SequenceGenerator( name = "report_sequence", sequenceName = "report_sequence", allocationSize = 1 )
  @GeneratedValue ( strategy = GenerationType.SEQUENCE, generator = "report_sequence" )
  private Long reportId;

  @Column(name = "description")
  private String description;

  @Lob
  @Column(name = "photo", columnDefinition="MEDIUMBLOB")   // Usato per definire il tipo di dato nel database SQL
  private byte[] fileImage;

  @Column(name = "latitude")
  private double latitude;

  @Column(name = "longitude")
  private double longitude;

  @Column(name = "creationDate", columnDefinition = "DATETIME(0)")
  private Date creationDate;

  @Column(name = "state")
  private boolean state;

  @Column(name = "cleaningDate", columnDefinition = "DATETIME(0)")
  private Date cleaningDate;

  // Relazione N:1 fra Segnalazione e Utente
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "userId", referencedColumnName = "id")
  private User user;


  // Relazione N:1 fra Segnalazione e Tipologia rifiuto
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trashTypeId", referencedColumnName = "id")
  private TrashType trashType;


  // Relazione N:1 fra Segnalazione e Dimensione rifiuto
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "trashSizeId", referencedColumnName = "id")
  private TrashSize trashSize;


  // Relazione N:1 fra Segnalazione e Cluster
  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "clusterId", referencedColumnName = "id")
  private Cluster cluster;


  // Costruttore
  public Report() {
  }

  // Costruttore parametrizzato
  public Report(String description, byte[] fileImage, double latitude, double longitude, Date creationDate, User user, TrashType trashType, TrashSize trashSize) {
    this.description = description;
    this.fileImage = fileImage;
    this.latitude = latitude;
    this.longitude = longitude;
    this.creationDate = creationDate;
    this.user = user;
    this.trashType = trashType;
    this.trashSize = trashSize;
  }

  // Getter e Setter
  public Long getReportId() {
    return reportId;
  }
  public void setReportId(Long reportId) {
    this.reportId = reportId;
  }

  public String getDescription() {
    return this.description;
  }
  public void setDescription(String description) {
    this.description = description;
  }

  public byte[] getFileImage() {
    return fileImage;
  }
  public void setFileImage(byte[] fileImage) {
    this.fileImage = fileImage;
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

  public Date getCreationDate() {
    return creationDate;
  }
  public void setCreationDate(Date creationDate) {
    this.creationDate = creationDate;
  }

  public boolean getState() {
    return state;
  }
  public void setState(boolean state) {
    this.state = state;
  }

  public Date getCleaningDate() {
    return cleaningDate;
  }
  public void setCleaningDate(Date datapulizia) {
    this.cleaningDate = datapulizia;
  }

  public User getUtente() {
    return user;
  }
  public void setUtente(User user) {
    this.user = user;
  }

  public TrashType getTrashType() {
    return trashType;
  }
  public void setTrashType(TrashType trashType) {
    this.trashType = trashType;
  }

  public TrashSize getTrashSize() {
    return trashSize;
  }
  public void setTrashSize(TrashSize trashSize) {
    this.trashSize = trashSize;
  }

  public Cluster getCluster() {
    return cluster;
  }
  public void setCluster(Cluster cluster) {
    this.cluster = cluster;
  }

}