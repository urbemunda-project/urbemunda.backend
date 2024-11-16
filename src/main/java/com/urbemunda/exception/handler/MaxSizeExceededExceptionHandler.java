package com.urbemunda.exception.handler;

import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ErrorRTO;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import java.util.ArrayList;
import java.util.List;

@ControllerAdvice
public class MaxSizeExceededExceptionHandler {

    // Exception Handler che non richiede di essere chiamato
    // Si attiva automaticamente nel caso in cui venga lanciata l'eccezione MaxUploadSizeExceededException,
    // quando la foto caricata supera la dimensione massima consentita
    @ExceptionHandler({MaxUploadSizeExceededException.class})
    public ResponseEntity<BaseResponseRTO> handleMaxUploadSizeExceededException(Exception e){

        ErrorRTO error = new ErrorRTO("La dimensione massima dell'immagine è di 15 MB!");
        List<ErrorRTO> errorRTOList = new ArrayList<>();
        errorRTOList.add(error);

        BaseResponseRTO response = new BaseResponseRTO(null, errorRTOList);

        return new ResponseEntity<>(response, HttpStatus.UNPROCESSABLE_ENTITY);

    }


}
