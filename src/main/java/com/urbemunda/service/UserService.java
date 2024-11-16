package com.urbemunda.service;

import com.urbemunda.entity.User;
import com.urbemunda.exception.user.UserNotFoundException;
import com.urbemunda.exception.report.ReportNotFoundException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.to.UserTO;
import com.urbemunda.dto.to.UserUpdateTO;


public interface UserService {

    /**
     * Aggiunge un utente al Database
     */
    BaseResponseRTO postUser(UserTO userTO) throws UserNotFoundException;

    /**
     * Prende un Utente dal Database
     */
    User getUser(Long userId) throws UserNotFoundException;

    /**
     * Prende un Utente (RTO) dal Database tramite il suo id
     */
    BaseResponseRTO getUserRTO(Long userId) throws UserNotFoundException;

    /**
     * Prende un Utente dal Database tramite l'email
     */
    User getUser(String email);

    /**
     * Prende l'id dell'Utente tramite l'email
     */
    Long getIdUser(String email);

    /**
     * Prende tutti gli Utenti (RTO) dal Database
     */
    BaseResponseRTO getUserRTO() throws UserNotFoundException;

    /**
     * Prende l'Utente (RTO) che ha creato una segnalazione
     */
    BaseResponseRTO getUserRTOReport(Long reportId) throws ReportNotFoundException;

    /**
     * Get del ranking utenti; prima quelli con più segnalazioni effettuate già pulite
     */
    BaseResponseRTO getRanking() throws ReportNotFoundException;

    /**
     * Aggiorna un Utente nel Database
     */
    BaseResponseRTO updateUser(Long userId, UserUpdateTO userTO) throws UserNotFoundException;

    /**
     * Elimina un Utente dal Database
     */
    BaseResponseRTO deleteUser(Long userId) throws UserNotFoundException;

}
