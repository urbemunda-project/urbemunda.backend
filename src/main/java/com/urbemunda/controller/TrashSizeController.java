package com.urbemunda.controller;

import com.urbemunda.exception.size.TrashSizeAlreadyExistsException;
import com.urbemunda.exception.size.TrashSizeNotFoundException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.service.TrashSizeService;
import com.urbemunda.dto.to.TrashSizeTO;
import com.urbemunda.validation.errors.CheckErrorsSize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/")
public class TrashSizeController {

    @Autowired
    private TrashSizeService trashSizeService;
    @Autowired
    private CheckErrorsSize checkErrorsSize;


    // Post di una dimensione rifiuto
    @PostMapping("/size")
    public ResponseEntity<BaseResponseRTO> postTrashSize(@RequestBody TrashSizeTO trashSizeTO){

        // Validazione delle informazioni fornite
        List<ErrorRTO> errorRTOList = this.checkErrorsSize.validate(trashSizeTO);

        if (!errorRTOList.isEmpty())
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        try {

            BaseResponseRTO response = this.trashSizeService.postTrashSize(trashSizeTO);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (TrashSizeAlreadyExistsException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        }
    }

    // Get di una dimensione rifiuto
    @GetMapping("/size/{trashSizeId}")
    public ResponseEntity<BaseResponseRTO> getTrashSizeRTO(@PathVariable Long trashSizeId){

        try {

            BaseResponseRTO response = this.trashSizeService.getTrashSizeRTO(trashSizeId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (TrashSizeNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Get di tutte le dimensioni rifiuto
    @GetMapping("/size")
    public ResponseEntity<BaseResponseRTO> getTrashSizeRTO() {

        try {

            BaseResponseRTO response = this.trashSizeService.getTrashSizeRTO();
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (TrashSizeNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Update di una dimensione rifiuto
    @PutMapping("/size/update/{trashSizeId}")
    public ResponseEntity<BaseResponseRTO> updateTrashSize(@PathVariable Long trashSizeId, @RequestBody TrashSizeTO trashSizeTO){

        // Validazione delle informazioni fornite
        List<ErrorRTO> errorRTOList = this.checkErrorsSize.validate(trashSizeTO);

        if (!errorRTOList.isEmpty())
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        try {

            BaseResponseRTO response = this.trashSizeService.updateTrashSize(trashSizeId, trashSizeTO);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (TrashSizeNotFoundException | TrashSizeAlreadyExistsException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Delete di una dimensione rifiuto
    @DeleteMapping("/size/delete/{trashSizeId}")
    public ResponseEntity<BaseResponseRTO> deleteTrashSize(@PathVariable Long trashSizeId){

        try {

            BaseResponseRTO response = this.trashSizeService.deleteTrashSize(trashSizeId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (TrashSizeNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

}
