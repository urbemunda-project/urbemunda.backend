package com.urbemunda.dto.rto;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ClusterRTO {

    private Long idCluster;
    private double latitude;
    private double longitude;
    private boolean state;
    private Long reportCount;
    private List<Long> reportId;
    private List<TrashTypeClusterRTO> trashTypeCluster;
    private List<TrashSizeClusterRTO> trashSizeCluster;


    public ClusterRTO isValid(){
        if (this.isState()) {return null;}
        else return this;
    }

}
