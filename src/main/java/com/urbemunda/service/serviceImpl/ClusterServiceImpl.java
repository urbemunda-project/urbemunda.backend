package com.urbemunda.service.serviceImpl;

import com.urbemunda.entity.Cluster;
import com.urbemunda.entity.Report;
import com.urbemunda.exception.cluster.ClusterNotFoundException;
import com.urbemunda.exception.cluster.ClusterNotValidException;
import com.urbemunda.repository.ClusterRepository;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ClusterRTO;
import com.urbemunda.service.ClusterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


@Service
public class ClusterServiceImpl implements ClusterService {


    @Autowired
    private ClusterRepository clusterRepository;


    // Salva un Cluster nel database
    public Cluster postCluster(Cluster cluster) {

        return this.clusterRepository.save(cluster);

    }

    // Prende un Cluster dal database (tramite coordinate Cluster)
    public Cluster getCluster(double codLat, double codLong) {

        return this.clusterRepository.findCluster(codLat, codLong);

    }

    // Prende un Cluster dal Database (tramite l'id del Cluster)
    public Cluster getCluster(Long clusterId) {

        return this.clusterRepository.findCluster(clusterId);

    }

    // Prende un Cluster (RTO) dal Database
    public BaseResponseRTO getClusterRTO(Long clusterId) throws ClusterNotValidException, ClusterNotFoundException {

        Cluster cluster = this.clusterRepository.findCluster(clusterId);

        if (cluster==null)
            throw new ClusterNotFoundException("Cluster non trovato ");

        ClusterRTO clusterRTO = new ClusterRTO(
                clusterId,
                cluster.getLatitude(),
                cluster.getLongitude(),
                cluster.isState(),
                this.clusterRepository.findReportNumber(clusterId),
                this.clusterRepository.findValidReports(clusterId),
                this.clusterRepository.findTrashTypeClusterRTO(clusterId),
                this.clusterRepository.findTrashSizeClusterRTO(clusterId)
        ).isValid(); // Annulla il cluster se già pulito

        if (clusterRTO == null || clusterRTO.getReportCount()==0)
            throw new ClusterNotValidException("Cluster già pulito o senza segnalazioni ");

        return new BaseResponseRTO(clusterRTO, null);

    }

    // Prende tutti i Cluster (RTO) dal Database
    public BaseResponseRTO getCluster() throws ClusterNotFoundException {

        List<ClusterRTO> clusterRTOS = new ArrayList<>();

        List<Long> clusterIdList = this.clusterRepository.findClusterId();

        if (clusterIdList.isEmpty())
            throw new ClusterNotFoundException("Nessun cluster trovato ");

        for(Long idCluster: clusterIdList) {

            ClusterRTO clusterRTO = null;

            try {
                clusterRTO = (ClusterRTO) this.getClusterRTO(idCluster).getBody();

            } catch (ClusterNotValidException ignored) { }

            if (clusterRTO!=null)
                clusterRTOS.add(clusterRTO);

        }

        return new BaseResponseRTO(clusterRTOS, null);

    }

    // Aggiorna un Cluster nel Database
    public BaseResponseRTO updateCluster(Long clusterId, Cluster cluster) throws ClusterNotFoundException {

        Cluster clusterToUpdate = this.clusterRepository.findCluster(clusterId);

        if (clusterToUpdate == null)
            throw new ClusterNotFoundException("Cluster non trovato ");

        clusterToUpdate.setLatitude(cluster.getLatitude());
        clusterToUpdate.setLongitude(cluster.getLongitude());
        clusterToUpdate.setReportList(cluster.getReportList());

        return new BaseResponseRTO(this.clusterRepository.save(clusterToUpdate), null);
    }

    // Elimina un Cluster dal Database
    public BaseResponseRTO deleteCluster(Long clusterId) throws ClusterNotFoundException, ClusterNotValidException {

        Cluster clusterToDelete = this.clusterRepository.findCluster(clusterId);

        ClusterRTO clusterToDeleteRTO = (ClusterRTO) this.getClusterRTO(clusterId).getBody();

        if (clusterToDelete == null)
            throw new ClusterNotFoundException("Cluster non trovato ");

        clusterToDelete.setState(true);
        this.setListToDone(clusterToDelete);
        this.clusterRepository.save(clusterToDelete);

        return new BaseResponseRTO(clusterToDeleteRTO, null);
    }

    //  Modifica il bit di stato di tutte le Segnalazioni di un Cluster e aggiorna la data di pulizia (pulizia effettuata)
    public void setListToDone(Cluster cluster) {

        for( Report i : cluster.getReportList()) {
            i.setState(true);
            i.setCleaningDate(new Date(System.currentTimeMillis()));
        }

    }

}

