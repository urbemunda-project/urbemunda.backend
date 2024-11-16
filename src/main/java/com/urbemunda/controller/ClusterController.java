package com.urbemunda.controller;

import com.urbemunda.entity.Cluster;
import com.urbemunda.exception.cluster.ClusterNotFoundException;
import com.urbemunda.exception.cluster.ClusterNotValidException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.service.ClusterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/")
public class ClusterController {

    @Autowired
    private ClusterService clusterService;


    // Get di un Cluster
    @GetMapping("/cluster/{clusterId}")
    public ResponseEntity<BaseResponseRTO> getClusterRTO(@PathVariable Long clusterId) {

        try {

            BaseResponseRTO response = this.clusterService.getClusterRTO(clusterId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ClusterNotValidException | ClusterNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        }
    }

    // Get di tutti i Cluster
    @GetMapping("/cluster")
    public ResponseEntity<BaseResponseRTO> getCluster() {

        try {

            BaseResponseRTO response = this.clusterService.getCluster();
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ClusterNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        }
    }

    // Update di un Cluster
    @PutMapping("/cluster/update/{clusterId}")
    public ResponseEntity<BaseResponseRTO> updateCluster(@PathVariable Long clusterId, @RequestBody Cluster cluster) {

        try {

            BaseResponseRTO response = this.clusterService.updateCluster(clusterId, cluster);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ClusterNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Delete di un Cluster
    // In realtà solo pulizia: modifica dello stato del Cluster e di tutte le Segnalazioni contenute
    @DeleteMapping("/cluster/delete/{clusterId}")//@RolesAllowed("ADMIN")
    public ResponseEntity<BaseResponseRTO> deleteCluster(@PathVariable Long clusterId) {

        try {

            BaseResponseRTO response = this.clusterService.deleteCluster(clusterId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ClusterNotValidException | ClusterNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        }
    }

}
