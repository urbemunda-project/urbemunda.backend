package com.urbemunda.controller;

import com.urbemunda.exception.user.UserAlreadyExistsException;
import com.urbemunda.exception.user.UserNotFoundException;
import com.urbemunda.exception.user.UserNotValidException;
import com.urbemunda.dto.to.UserUpdateTO;
import com.urbemunda.validation.ValidateRequest;
import com.urbemunda.validation.errors.CheckErrorsUser;
import com.urbemunda.exception.report.ReportNotFoundException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.service.UserService;
import com.urbemunda.dto.to.UserTO;
import com.urbemunda.validation.errors.CheckErrorsUserUpdate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController @RequestMapping(path = "/")
public class UserController {


    @Autowired
    private ValidateRequest validateRequest;
    @Autowired
    private UserService userService;
    @Autowired
    private CheckErrorsUser checkErrorsUser;
    @Autowired
    private CheckErrorsUserUpdate checkErrorsUserUpdate;


    // Post di un utente
    @PostMapping("/users")
    public ResponseEntity<BaseResponseRTO> postUser(@RequestBody UserTO newUserTO) {

        // Validazione delle informazioni fornite
        List<ErrorRTO> errorRTOList = checkErrorsUser.validate(newUserTO);

        if (!errorRTOList.isEmpty()) {
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);
        }

        try {

            BaseResponseRTO response = this.userService.postUser(newUserTO);
            return new ResponseEntity<>(response, HttpStatus.CREATED);

        } catch (UserAlreadyExistsException e) {

            ErrorRTO error = new ErrorRTO(e.getMessage());
            errorRTOList.add(error);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        }
    }

    // Get di un utente
    @GetMapping("/users/singleuser/{userId}")
    public ResponseEntity<BaseResponseRTO> getUserRTO(@PathVariable Long userId) {

        try {

            BaseResponseRTO response = this.userService.getUserRTO(userId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (UserNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Get di tutti gli utenti
    @GetMapping("/users")
    public ResponseEntity<BaseResponseRTO> getUserRTO() {

        try {

            BaseResponseRTO response = this.userService.getUserRTO();
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (UserNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Get dell'utente che ha creato la segnalazione specificato dall'id segnalazione
    @GetMapping("/users/reportuser/{reportId}")
    public ResponseEntity<BaseResponseRTO> getUserRTOReport(@PathVariable Long reportId) {

        try {

            BaseResponseRTO response = this.userService.getUserRTOReport(reportId);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ReportNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);

            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Get del ranking utenti
    @GetMapping("/ranking")
    public ResponseEntity<BaseResponseRTO> getRanking() {

        try {

            BaseResponseRTO response = this.userService.getRanking();
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (ReportNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            List<ErrorRTO> errorRTOList = new ArrayList<>();
            errorRTOList.add(errorRTO);
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.NOT_FOUND);

        }
    }

    // Update di un utente
    @PutMapping("/users/update/{userId}")
    public ResponseEntity<BaseResponseRTO> updateUser(@PathVariable Long userId, @RequestBody UserUpdateTO userUpdateTO) {

        // Validazione delle informazioni fornite
        List<ErrorRTO> errorRTOList = checkErrorsUserUpdate.validate(userUpdateTO);

        if (!errorRTOList.isEmpty()) {
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);
        }

        try {

            // Verifica che l'utente possa eseguire la richiesta, altrimenti lancia UserNotValidException
            this.validateRequest.validateUserDelete(userId);

            BaseResponseRTO response = this.userService.updateUser(userId, userUpdateTO);
            return new ResponseEntity<>(response, HttpStatus.OK);

        } catch (UserNotFoundException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.UNPROCESSABLE_ENTITY);

        } catch (UserNotValidException e) {

            ErrorRTO errorRTO = new ErrorRTO(e.getMessage());
            errorRTOList.add(errorRTO);
            return new ResponseEntity<>(new BaseResponseRTO(null, errorRTOList), HttpStatus.FORBIDDEN);

        }
    }


    // Delete di un utente
    @DeleteMapping("/users/delete/{userId}")   //
    public ResponseEntity<BaseResponseRTO> deleteUser(@PathVariable Long userId) {

        try {

            // Verifica che l'utente possa eseguire la richiesta, altrimenti lancia UserNotValidException
            this.validateRequest.validateUserDelete(userId);

            BaseResponseRTO deletedUserRTOResponse = this.userService.deleteUser(userId);
            return new ResponseEntity<>(deletedUserRTOResponse, HttpStatus.OK);

        } catch (UserNotFoundException e) {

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