package com.urbemunda.service.serviceImpl;

import com.urbemunda.dto.rto.PageRTO;
import com.urbemunda.entity.*;
import com.urbemunda.exception.paging.PageNotFoundException;
import com.urbemunda.exception.report.FileImageNotFoundException;
import com.urbemunda.exception.report.ReportNotFoundException;
import com.urbemunda.exception.size.TrashSizeNotFoundException;
import com.urbemunda.exception.sorting.OrderTypeNotValidException;
import com.urbemunda.exception.type.TrashTypeNotFoundException;
import com.urbemunda.repository.*;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ReportRTO;
import com.urbemunda.dto.rto.UserRTO;
import com.urbemunda.security.filters.JwtTokenFilter;
import com.urbemunda.security.models.JwtTokenUtil;
import com.urbemunda.service.ReportService;
import com.urbemunda.dto.to.ReportTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.*;


@Service
public class ReportServiceImpl implements ReportService {


    @Autowired
    private ReportRepository reportRepository;
    @Autowired
    private ClusterServiceImpl clusterService;
    @Autowired
    private UserServiceImpl userService;
    @Autowired
    private TrashTypeServiceImpl trashTypeService;
    @Autowired
    private TrashSizeServiceImpl trashSizeService;
    @Autowired
    private JwtTokenFilter jwtTokenFilter;
    @Autowired
    private JwtTokenUtil jwtTokenUtil;
    @Autowired
    private ClusterRepository clusterRepository;


    // Aggiunge una Segnalazione al Database
    public BaseResponseRTO postReport(ReportTO reportTO, MultipartFile fileImage) throws IOException, TrashTypeNotFoundException, ReportNotFoundException, FileImageNotFoundException, TrashSizeNotFoundException {

        // Converto le informazione ricevute in un oggetto Report
        Report report = fromTOtoReport(reportTO, fileImage);

        // Creo il Cluster a partire dalle coordinate della segnalazione
        Cluster newCluster = genCluster(reportTO);

        // Cerco se esiste già un Cluster con quelle coordinate
        Cluster cluster = this.clusterService.getCluster(newCluster.getLatitude(), newCluster.getLongitude());

        // Se non esiste assegno il nuovo Cluster alla segnalazione (successivamente lo salverò nel database)
        if (cluster == null) {
            report.setCluster(newCluster);

        // Se il Cluster esiste e non è stato pulito questo sarà il nuovo Cluster
        } else if (!cluster.isState()) {
            newCluster = cluster;
            report.setCluster(newCluster);

        // Se il Cluster esiste ed è pulito, cambio il suo stato visto che sto per aggiungergli una nuova segnalazione
        } else {
            cluster.setState(false);
            newCluster = this.clusterService.getCluster(newCluster.getLatitude(), newCluster.getLongitude());
            report.setCluster(newCluster);
        }

        // Salvo il Cluster nel database
        this.clusterService.postCluster(newCluster);

        // Salvo la segnalazione nel database
        Report newReport = this.reportRepository.save(report);

        // Restituisco la segnalazione (RTO)
        ReportRTO newReportRTO = (ReportRTO) this.getReport(newReport.getReportId()).getBody();
        return new BaseResponseRTO(newReportRTO, null);

    }

    // Prende una Segnalazione (RTO) dal Database tramite id
    public BaseResponseRTO getReport(Long reportId) throws ReportNotFoundException {

        UserRTO userRTO = (UserRTO) userService.getUserRTOReport(reportId).getBody();
        ReportRTO reportRTO = this.reportRepository.findReportRTO(reportId);
        reportRTO.setUserRTO(userRTO);

        return new BaseResponseRTO(reportRTO, null);

    }

    // Prende tutte le Segnalazioni (RTO) dell'utente, paginate e ordinate
    public BaseResponseRTO getReportsPagingSortingUser(int page, String orderType) throws ReportNotFoundException, PageNotFoundException, OrderTypeNotValidException {

        List<ReportRTO> reportsPage = new ArrayList<>();
        List<ReportRTO> reportsList = new ArrayList<>();
        List<Long> reportIdList;

        // Estraggo l'id utente a partire dal token JWT
        Long userId = jwtTokenUtil.extractIdUser(this.jwtTokenFilter.getJwtTokenUtil().extractEmail(jwtTokenFilter.getTokenJwt()));

        // Switch case per prendere la lista degli id delle segnalazioni ordinate in maniera corretta
        switch(orderType){
            case "latest":
                reportIdList = this.reportRepository.findReportIdLatestUser(userId);
                break;
            case "oldest":
                reportIdList = this.reportRepository.findReportIdOldestUser(userId);
                break;
            case "cleaned":
                reportIdList = this.reportRepository.findReportIdCleanedUser(userId);
                break;
            case "not_cleaned":
                reportIdList = this.reportRepository.findReportIdNotCleanedUser(userId);
                break;
            default:
                throw new OrderTypeNotValidException("Tipo di ordinamento non valido ");
        }

        if (reportIdList.isEmpty())
            throw new ReportNotFoundException("Nessuna segnalazione presente ");

        // Crea la lista di segnalazioni (RTO) a partire dagli id
        for (Long id : reportIdList) {
            reportsList.add((ReportRTO) this.getReport(id).getBody());
        }

        // Calcolo del numero di pagine totali
        int totPageNumber = (int) Math.ceil(reportsList.size()/10.0);

        // Verifica se la pagina richiesta esiste
        if (page>totPageNumber || page <=0)
            throw new PageNotFoundException("Pagina non trovata ");

        // Creazione della pagina
        int firstElement_Page = page * 10 - 10;
        for (int i = 0; i < 10 && i < (reportsList.size()-firstElement_Page); i++) {
            reportsPage.add(reportsList.get(firstElement_Page + i));
        }

        // Restituisce la pagina
        PageRTO pageRTO = new PageRTO(totPageNumber,reportsPage);
        return new BaseResponseRTO(pageRTO, null);

    }


    // Prende tutte le Segnalazioni (RTO) non ancora pulite, paginate e ordinate (per l'admin)
    public BaseResponseRTO getReportsPagingSortingAdmin(int page, String orderType) throws ReportNotFoundException, PageNotFoundException, OrderTypeNotValidException {

        // Logica identica a quella del metodo precedente
        List<ReportRTO> reportsPage = new ArrayList<>();
        List<ReportRTO> reportsList = new ArrayList<>();
        List<Long> reportIdList;

        switch(orderType){
            case "latest":
                reportIdList = this.reportRepository.findReportIdLatestAdmin();
                break;
            case "oldest":
                reportIdList = this.reportRepository.findReportIdOldestAdmin();
                break;
            default:
                throw new OrderTypeNotValidException("Tipo di ordinamento non valido ");
        }

        if (reportIdList.isEmpty())
            throw new ReportNotFoundException("Nessuna segnalazione presente ");

        for (Long id : reportIdList) {
            reportsList.add((ReportRTO) this.getReport(id).getBody());
        }
        int totPageNumber = (int) Math.ceil(reportsList.size()/10.0);

        if (page>totPageNumber || page <=0)
            throw new PageNotFoundException("Pagina non trovata ");

        int firstElement_Page = page * 10 - 10;
        for (int i = 0; i < 10 && i < (reportsList.size()-firstElement_Page); i++) {
            reportsPage.add(reportsList.get(firstElement_Page + i));
        }

        PageRTO pageRTO = new PageRTO(totPageNumber,reportsPage);
        return new BaseResponseRTO(pageRTO, null);

    }

    // Prende tutte le Segnalazioni (RTO) di un determinato Cluster (per admin)
    public BaseResponseRTO getClusterReports( Long clusterId) throws ReportNotFoundException {

        List<ReportRTO> reportsList = new ArrayList<>();
        List<Long> reportIdList = new ArrayList<>();

        reportIdList = this.clusterRepository.findValidReports(clusterId);

        if (reportIdList.isEmpty())
            throw new ReportNotFoundException("Cluster inesistente o pulito ");

        for (Long id : reportIdList) {
            reportsList.add((ReportRTO) this.getReport(id).getBody());
        }

        return new BaseResponseRTO(reportsList, null);

    }

    // Aggiorna una Segnalazione nel database
    public BaseResponseRTO updateReport(Long reportId, ReportTO reportTO, MultipartFile fileImage) throws IOException, TrashTypeNotFoundException, FileImageNotFoundException, TrashSizeNotFoundException {

        Report reportToUpdate = reportRepository.findById(reportId).orElseThrow();

        Report newReport = fromTOtoReportUpdate(reportTO, fileImage, reportId);

        reportToUpdate.setFileImage(newReport.getFileImage());
        reportToUpdate.setDescription(reportTO.getDescription());
        reportToUpdate.setTrashSize(newReport.getTrashSize());
        reportToUpdate.setTrashType(newReport.getTrashType());
        reportToUpdate.setState(newReport.getState());

        reportRepository.save(reportToUpdate);

        ReportRTO reportRTO = reportRepository.findReportRTO(reportId);

        return new BaseResponseRTO(reportRTO, null);

    }

    // Elimina una Segnalazione dal database
    public BaseResponseRTO deleteReport(Long reportId) throws ReportNotFoundException {

        ReportRTO reportToDelete = (ReportRTO) this.getReport(reportId).getBody();

        if (reportToDelete==null)
            throw new ReportNotFoundException("Segnalazione non trovata ");

        reportRepository.deleteById(reportId);

        return new BaseResponseRTO(reportToDelete, null);

    }


    // Genera un nuovo Cluster a partire dalle coordinate esatte di una segnalazione
    public Cluster genCluster(ReportTO reportTO) {

        double codLat = Math.round(reportTO.getLatitude() * 1000) / 1000.0;
        double codLon = Math.round(reportTO.getLongitude() * 1000) / 1000.0;

        return new Cluster(codLat, codLon);

    }

    // Converte una Segnalazione (TO) in un oggetto della classe Report
    public Report fromTOtoReport(ReportTO reportTO, MultipartFile fileImage) throws IOException, TrashTypeNotFoundException, FileImageNotFoundException, TrashSizeNotFoundException {

        User newUser = userService.getUser(this.jwtTokenUtil.extractIdUser(this.jwtTokenFilter.getJwtTokenUtil().extractEmail(this.jwtTokenFilter.getTokenJwt())));
        TrashType newTrashType = trashTypeService.getTrashType(reportTO.getTrashType());
        TrashSize newTrashSize = (TrashSize) trashSizeService.getTrashSize(reportTO.getTrashSize()).getBody();
        Date creationDate = new Date(System.currentTimeMillis());

        if (fileImage.isEmpty())
            throw new FileImageNotFoundException("La segnalazione non è valida senza una foto ");

        return new Report(reportTO.getDescription(), fileImage.getBytes(), reportTO.getLatitude(), reportTO.getLongitude(), creationDate, newUser, newTrashType, newTrashSize);

    }

    // Converte una Segnalazione (TO) in un oggetto della classe Report (usato per l'update, può anche non essere aggiornata la foto)
    public Report fromTOtoReportUpdate(ReportTO reportTO, MultipartFile fileImage, Long reportId) throws IOException, TrashTypeNotFoundException, FileImageNotFoundException, TrashSizeNotFoundException {

        User newUser = userService.getUser(this.jwtTokenUtil.extractIdUser(this.jwtTokenFilter.getJwtTokenUtil().extractEmail(this.jwtTokenFilter.getTokenJwt())));
        TrashType newTrashType = trashTypeService.getTrashType(reportTO.getTrashType());
        TrashSize newTrashSize = (TrashSize) trashSizeService.getTrashSize(reportTO.getTrashSize()).getBody();
        Date creationDate = new Date(System.currentTimeMillis());

        byte[] image;

        if (fileImage.isEmpty())
            image = this.reportRepository.findReportFileImage(reportId);
        else
            image = fileImage.getBytes();

        return new Report(reportTO.getDescription(), image, reportTO.getLatitude(), reportTO.getLongitude(), creationDate, newUser, newTrashType, newTrashSize);

    }

}
