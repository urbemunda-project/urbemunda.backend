package com.urbemunda.service;

import com.urbemunda.entity.Cluster;
import com.urbemunda.entity.Report;
import com.urbemunda.exception.paging.PageNotFoundException;
import com.urbemunda.exception.report.FileImageNotFoundException;
import com.urbemunda.exception.report.ReportNotFoundException;
import com.urbemunda.exception.size.TrashSizeNotFoundException;
import com.urbemunda.exception.sorting.OrderTypeNotValidException;
import com.urbemunda.exception.type.TrashTypeNotFoundException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ReportRTO;
import com.urbemunda.dto.to.ReportTO;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Map;


public interface ReportService {


    /**
     * Aggiunge una Segnalazione al Database
     */
    BaseResponseRTO postReport(ReportTO reportTO, MultipartFile fileImage) throws IOException, TrashTypeNotFoundException, ReportNotFoundException, FileImageNotFoundException, TrashSizeNotFoundException;

    /**
     * Prende una Segnalazione (RTO) dal Database tramite id
     */
    BaseResponseRTO getReport(Long idSegnalazione) throws ReportNotFoundException;

    /**
     * Prende tutte le Segnalazioni (RTO) dell'utente, paginate e ordinate
     */
    BaseResponseRTO getReportsPagingSortingUser(int page, String orderType) throws ReportNotFoundException, PageNotFoundException, OrderTypeNotValidException;

    /**
     * Prende tutte le Segnalazioni (RTO) non ancora pulite, paginate e ordinate (per l'admin)
     */
    BaseResponseRTO getReportsPagingSortingAdmin(int page, String orderType) throws ReportNotFoundException, PageNotFoundException, OrderTypeNotValidException;

    /**
     * Prende tutte le Segnalazioni (RTO) di un determinato Cluster (per admin)
     */
    BaseResponseRTO getClusterReports( Long clusterId) throws ReportNotFoundException;

    /**
     * Aggiorna una Segnalazione nel database
     */
    BaseResponseRTO updateReport(Long reportId, ReportTO reportTO, MultipartFile fileImage) throws IOException, TrashTypeNotFoundException, FileImageNotFoundException, TrashSizeNotFoundException;

    /**
     * limina una Segnalazione dal database
     */
    BaseResponseRTO deleteReport(Long reportId) throws ReportNotFoundException;

    /**
     * Genera un nuovo Cluster a partire dalle coordinate esatte di una segnalazione
     */
    Cluster genCluster(ReportTO reportTO);

    /**
     * Converte una Segnalazione (TO) in un oggetto della classe Report
     */
    Report fromTOtoReport(ReportTO reportTO, MultipartFile fileImage) throws IOException, TrashTypeNotFoundException, FileImageNotFoundException, TrashSizeNotFoundException;

}
