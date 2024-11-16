package com.urbemunda.controller;


import com.urbemunda.validation.errors.CheckErrorsType;
import com.urbemunda.exception.type.TrashTypeAlreadyExistsException;
import com.urbemunda.exception.type.TrashTypeNotFoundException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.service.serviceImpl.TrashTypeServiceImpl;
import com.urbemunda.dto.to.TrashTypeTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(path = "/")
public class TrashTypeController {

    @Autowired
    private TrashTypeServiceImpl trashTypeService;
    @Autowired
    private CheckErrorsType checkErrorsType;


    // Post di una tipologia rifiuto
    @PostMapping("/type")
    public ResponseEntity<BaseResponseRTO> postTrashType(@RequestBody TrashTypeTO trashTypeTO){

        // Validazione delle informazioni fornite
        List<ErrorRTO> errorRTOList = this.checkErrorsType.validate(trashTypeTO);

        if (!errorRTOList.isEmpty())
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        try {

            BaseResponseRTO response = this.trashTypeService.postTrashType(trashTypeTO);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (TrashTypeAlreadyExistsException e){

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        }
    }

    // Get di una tipologia rifiuto
    @GetMapping("/type/{trashTypeId}")
    public ResponseEntity<BaseResponseRTO> getTrashType(@PathVariable Long trashTypeId){

        try {

            BaseResponseRTO response = this.trashTypeService.getTrashTypeRTO(trashTypeId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (TrashTypeNotFoundException e){

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Get di tutte le tipologie rifiuto
    @GetMapping("/type")
    public ResponseEntity<BaseResponseRTO> getTrashType() {

        try {

            BaseResponseRTO response = this.trashTypeService.getTrashTypeRTO();
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (TrashTypeNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);
        }
    }

    //Update di una tipologia rifiuto
    @PutMapping("/type/update/{trashTypeId}")
    public ResponseEntity<BaseResponseRTO> updateTrashType(@PathVariable Long trashTypeId, @RequestBody TrashTypeTO trashTypeTO){

        // Validazione delle informazioni fornite
        List<ErrorRTO> errorRTOList = this.checkErrorsType.validate(trashTypeTO);

        if (!errorRTOList.isEmpty())
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        try {

            BaseResponseRTO response = this.trashTypeService.updateTrashType(trashTypeId, trashTypeTO);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (TrashTypeNotFoundException | TrashTypeAlreadyExistsException e){

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Delete di una tipologia rifiuto
    @DeleteMapping("/type/delete/{trashTypeId}")
    public ResponseEntity<BaseResponseRTO> deleteTrashType(@PathVariable Long trashTypeId) throws TrashTypeNotFoundException {

        try {

            BaseResponseRTO response = this.trashTypeService.deleteTrashType(trashTypeId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (TrashTypeNotFoundException e){

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

}
