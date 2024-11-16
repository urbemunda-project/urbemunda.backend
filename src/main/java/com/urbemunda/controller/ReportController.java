package com.urbemunda.controller;

import com.urbemunda.exception.paging.PageNotFoundException;
import com.urbemunda.exception.report.FileImageNotFoundException;
import com.urbemunda.exception.report.ReportNotFoundException;
import com.urbemunda.exception.size.TrashSizeNotFoundException;
import com.urbemunda.exception.sorting.OrderTypeNotValidException;
import com.urbemunda.exception.type.TrashTypeNotFoundException;
import com.urbemunda.exception.user.UserNotValidException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.service.serviceImpl.ReportServiceImpl;
import com.urbemunda.dto.to.ReportTO;
import com.urbemunda.validation.ValidateRequest;
import com.urbemunda.validation.errors.CheckErrorsReport;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping(path = "/")
public class ReportController {

    @Autowired
    private ReportServiceImpl reportService;
    @Autowired
    private CheckErrorsReport checkErrorsReport;
    @Autowired
    private ValidateRequest validateRequest;


    // Post di una segnalazione
    @PostMapping(path = "/reports", consumes = {"multipart/form-data"})
    public ResponseEntity<BaseResponseRTO> createReport(@RequestPart("data") ReportTO reportTO,
                @RequestPart("file") MultipartFile file) {

        // Validazione delle informazioni fornite
        List<ErrorRTO> errorRTOList = this.checkErrorsReport.validate(reportTO);

        if (!errorRTOList.isEmpty())
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        try {

            BaseResponseRTO response = this.reportService.postReport(reportTO, file);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch ( Exception e ) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        }
    }

    // Get di una segnalazione
    @GetMapping("/reports/{reportId}")
    public ResponseEntity<BaseResponseRTO> getReport(@PathVariable Long reportId) {

        try {

            BaseResponseRTO response = this.reportService.getReport(reportId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ReportNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);
        }
    }

    // Get di tutte le segnalazioni dell'utente (paginate e ordinate)
    @GetMapping("/reports/user/paging/{pageNumber}/orderby/{orderType}")
    public ResponseEntity<BaseResponseRTO> getReportsUser(@PathVariable("pageNumber") int pageNumber, @PathVariable("orderType") String orderType ) {

        try {

            BaseResponseRTO response = this.reportService.getReportsPagingSortingUser(pageNumber, orderType);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ReportNotFoundException | PageNotFoundException | OrderTypeNotValidException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Get di tutte le segnalazioni
    @GetMapping("/reports/admin/paging/{pageNumber}/orderby/{orderType}")
    public ResponseEntity<BaseResponseRTO> getReportsAdmin(@PathVariable("pageNumber") int pageNumber, @PathVariable("orderType") String orderType ) {

        try {

            BaseResponseRTO response = this.reportService.getReportsPagingSortingAdmin(pageNumber, orderType);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ReportNotFoundException | PageNotFoundException | OrderTypeNotValidException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Get di tutte le segnalazioni di un cluster (solo admin)
    @GetMapping("/reports/cluster/{clusterId}")
    public ResponseEntity<BaseResponseRTO> getClusterReports(@PathVariable("clusterId") Long clusterId ) {

        try {

            BaseResponseRTO response = this.reportService.getClusterReports(clusterId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ReportNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }


    // Update di una segnalazione
    @PutMapping("/reports/update/{reportId}")
    public ResponseEntity<BaseResponseRTO> updateReport(@PathVariable Long reportId,
                                                        @RequestPart("data") ReportTO reportTO,
                                                        @RequestPart("file") MultipartFile file) {

        // Validazione delle informazioni fornite
        List<ErrorRTO> errorRTOList = this.checkErrorsReport.validate(reportTO);

        if (!errorRTOList.isEmpty())
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        try {

            // Verifica che l'utente possa eseguire la richiesta, altrimenti lancio UserNotValidException
            this.validateRequest.validateUserReport(reportId);

            BaseResponseRTO response = this.reportService.updateReport(reportId, reportTO, file);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (IOException | TrashTypeNotFoundException | FileImageNotFoundException | TrashSizeNotFoundException | ReportNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        } catch (UserNotValidException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.FORBIDDEN);

        }
    }

    // Delete di una segnalazione
    @DeleteMapping("/reports/delete/{reportId}")
    public ResponseEntity<BaseResponseRTO> deleteReport(@PathVariable Long reportId) {

        try {

            // Verifica che l'utente possa eseguire la richiesta, altrimenti lancia UserNotValidException
            this.validateRequest.validateUserReport(reportId);

            BaseResponseRTO response = this.reportService.deleteReport(reportId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ReportNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        } catch (UserNotValidException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.FORBIDDEN);

        }
    }

}
