package com.urbemunda.dto.rto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ReportRTO {


    private Long reportId;
    private String description;
    private byte[] fileImage;
    private double latitude;
    private double longitude;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date creationDate;
    private boolean state;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private Date cleaningDate;
    private UserRTO userRTO;
    private String trashType;
    private String trashSize;
    private Long clusterId;

    // Usato da una query
    public ReportRTO(Long reportId,String description, byte[] fileImage, double latitude, double longitude, Date creationDate, boolean state, Date cleaningDate, String trashType, String trashSize, Long clusterId) {
        this.reportId = reportId;
        this.description = description;
        this.fileImage = fileImage;
        this.latitude = latitude;
        this.longitude = longitude;
        this.creationDate = creationDate;
        this.state = state;
        this.cleaningDate = cleaningDate;
        this.trashType = trashType;
        this.trashSize = trashSize;
        this.clusterId = clusterId;
    }
}
