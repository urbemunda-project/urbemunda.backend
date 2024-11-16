package com.urbemunda.service;

import com.urbemunda.entity.Cluster;
import com.urbemunda.exception.cluster.ClusterNotFoundException;
import com.urbemunda.exception.cluster.ClusterNotValidException;
import com.urbemunda.dto.rto.BaseResponseRTO;

import java.util.List;


public interface ClusterService {


    /**
     * Salva un Cluster nel database
     */
    Cluster postCluster(Cluster cluster);

    /**
     * Prende un Cluster dal database (tramite coordinate Cluster)
     */
    Cluster getCluster(double codLat, double codLong);

    /**
     * Prende un Cluster dal Database (tramite l'id del Cluster)
     */
    Cluster getCluster(Long clusterId);

    /**
     * Prende un Cluster (RTO) dal Database
     */
    BaseResponseRTO getClusterRTO(Long clusterId) throws ClusterNotValidException, ClusterNotFoundException;

    /**
     * Prende tutti i Cluster (RTO) dal Database
     */
    BaseResponseRTO getCluster() throws ClusterNotFoundException;

    /**
     * Aggiorna un Cluster nel Database
     */
    BaseResponseRTO updateCluster(Long clusterId, Cluster cluster) throws ClusterNotFoundException;

    /**
     * Elimina un Cluster dal Database
     */
    BaseResponseRTO deleteCluster(Long clusterId) throws ClusterNotFoundException, ClusterNotValidException;

    /**
     * Modifica il bit di stato di tutte le Segnalazioni di un Cluster (pulizia effettuata)
     */
    void setListToDone(Cluster cluster);

}
