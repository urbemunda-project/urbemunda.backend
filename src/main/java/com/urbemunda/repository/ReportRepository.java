package com.urbemunda.repository;

import com.urbemunda.entity.Report;
import com.urbemunda.dto.rto.ReportRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface ReportRepository extends JpaRepository<Report, Long> {

    // Query per prendere una segnalazione (RTO) con l'id della segnalazione
    @Query("SELECT new com.urbemunda.dto.rto.ReportRTO(r.reportId, r.description, r.fileImage, r.latitude, r.longitude, r.creationDate,r.state, r.cleaningDate, t.type, s.size, c.id) " +
            "FROM Report r JOIN r.user u JOIN r.trashType t JOIN r.trashSize s JOIN r.cluster c " +
            "WHERE r.reportId = :reportId ")
    ReportRTO findReportRTO(@Param("reportId") Long reportId);

    // Query che trova gli Id delle segnalazioni di un utente ordinate dalla più recente
    @Query( "SELECT r.fileImage " +
            "FROM Report r " +
            "WHERE r.reportId = :reportId ")
    byte[] findReportFileImage(@Param("reportId") Long reportId);


    // Query che trova gli Id delle segnalazioni di un utente ordinate dalla più recente
    @Query( "SELECT r.id " +
            "FROM Report r JOIN r.user u " +
            "WHERE u.id = :userId " +
            "ORDER BY r.creationDate DESC")
    List<Long> findReportIdLatestUser(@Param("userId") Long userId);

    // Query che trova gli Id delle segnalazioni di un utente ordinate dalla meno recente
    @Query( "SELECT r.id " +
            "FROM Report r JOIN r.user u " +
            "WHERE u.id = :userId " +
            "ORDER BY r.creationDate")
    List<Long> findReportIdOldestUser(@Param("userId") Long userId);

    // Query che trova gli Id delle segnalazioni già pulite di un utente (ordinate dalla più recente)
    @Query( "SELECT r.id " +
            "FROM Report r JOIN r.user u " +
            "WHERE u.id = :userId AND r.state = true " +
            "ORDER BY r.creationDate DESC")
    List<Long> findReportIdCleanedUser(@Param("userId") Long userId);

    // Query che trova gli Id delle segnalazioni già pulite di un utente (ordinate dalla più recente)
    @Query( "SELECT r.id " +
            "FROM Report r JOIN r.user u " +
            "WHERE u.id = :userId AND r.state = false " +
            "ORDER BY r.creationDate DESC")
    List<Long> findReportIdNotCleanedUser(@Param("userId") Long userId);

    // Query che trova gli Id di tutte le segnalazioni pulite ordinate dalla più recente
    @Query( "SELECT r.id " +
            "FROM Report r " +
            "WHERE r.state = false " +
            "ORDER BY r.creationDate DESC")
    List<Long> findReportIdLatestAdmin();

    // Query che trova gli Id di tutte le segnalazioni pulite ordinate dalla meno recente
    @Query( "SELECT r.id " +
            "FROM Report r " +
            "WHERE r.state = false " +
            "ORDER BY r.creationDate")
    List<Long> findReportIdOldestAdmin();

}
