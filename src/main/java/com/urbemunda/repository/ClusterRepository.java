package com.urbemunda.repository;

import com.urbemunda.entity.Cluster;
import com.urbemunda.dto.rto.TrashSizeClusterRTO;
import com.urbemunda.dto.rto.TrashTypeClusterRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClusterRepository extends JpaRepository<Cluster, Long> {

    // Query per prendere un cluster con l'id del cluster
    @Query( "SELECT c " +
            "FROM Cluster c " +
            "WHERE c.id = :clusterId")
    Cluster findCluster(@Param("clusterId")Long clusterId);

    // Query per prendere un cluster, conoscendo latitudine e longitudine
    @Query( "SELECT c " +
            "FROM Cluster c " +
            "WHERE c.latitude = :codLat AND c.longitude = :codLong")
    Cluster findCluster(@Param("codLat") double codLat, @Param("codLong") double codLong);

    // Query per prendere gli id delle segnalazioni appartenenti allo stesso cluster
    @Query( "SELECT r.reportId " +
            "FROM Report r JOIN r.cluster c " +
            "WHERE c.id = :clusterId  ")
    List<Long> findReportIdCluster(@Param("clusterId")Long clusterId);

    // Query per prendere una lista con tutti gli idCluster
    @Query( "SELECT c.id " +
            "FROM Cluster c")
    List<Long> findClusterId();

    // Query per prendere la lista degli id delle Segnalazioni presenti nel Cluster non ancora pulite
    @Query( "SELECT r.reportId " +
            "FROM Report r join r.cluster c " +
            "WHERE c.id = :clusterId AND r.state = false")
    List<Long> findValidReports(@Param("clusterId")Long clusterId);

    // Query per prendere una lista di Tipologie Rifiuto (RTO) di un Cluster
    @Query( "SELECT new com.urbemunda.dto.rto.TrashTypeClusterRTO(t.type, COUNT(t) ) " +
            "FROM Report r JOIN r.trashType t " +
            "WHERE r.cluster.id = :clusterId AND r.state = false " +
            "GROUP BY t.type " +
            "ORDER BY COUNT(t) DESC")
    List<TrashTypeClusterRTO> findTrashTypeClusterRTO(@Param("clusterId") Long clusterId);

    // Query per prendere una lista di Dimensioni Rifiuto (RTO) di un Cluster
    @Query( "SELECT new com.urbemunda.dto.rto.TrashSizeClusterRTO(s.size, COUNT(s)) " +
            "FROM Report r JOIN r.trashSize s " +
            "WHERE r.cluster.id = :clusterId AND r.state = false " +
            "GROUP BY s.size " +
            "ORDER BY COUNT(s) DESC")
    List<TrashSizeClusterRTO> findTrashSizeClusterRTO(@Param("clusterId") Long clusterId);

    // Query per prendere il numero di Segnalazioni valide di un Cluster
    @Query( "SELECT COUNT(r) " +
            "FROM Report r JOIN r.cluster c " +
            "WHERE r.cluster.id = :clusterId AND r.state = 0")
    Long findReportNumber(@Param("clusterId") Long clusterId);
}
