package com.urbemunda.validation;

import com.urbemunda.exception.report.ReportNotFoundException;
import com.urbemunda.exception.user.UserNotValidException;
import com.urbemunda.dto.rto.UserRTO;
import com.urbemunda.security.filters.JwtTokenFilter;
import com.urbemunda.security.models.JwtTokenUtil;
import com.urbemunda.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidateRequest {

    @Autowired
    private UserService userService;
    @Autowired
    private JwtTokenFilter jwtTokenFilter;
    @Autowired
    private JwtTokenUtil jwtTokenUtil;


    /**
     * Metodo usato per verificare che l'utente richiedente modifichi solo le proprie segnalazioni e non quelle di altri utenti
     * @throws ReportNotFoundException
     * @throws UserNotValidException
     */
    public void validateUserReport(Long reportId) throws ReportNotFoundException, UserNotValidException {

        // Solo l'utente che ha creato la segnalazione può eliminarla
        // Utente richiedente
        UserRTO requestingUser = (UserRTO) userService
                .getUserRTO(
                        this.jwtTokenUtil.extractIdUser
                                (this.jwtTokenFilter.getJwtTokenUtil().extractEmail
                                        (this.jwtTokenFilter.getTokenJwt())
                                )
                )
                .getBody();
        // Utente che ha creato la segnalazione
        UserRTO reportUser = (UserRTO) userService.getUserRTOReport(reportId).getBody();
        // L'utente richiedente e l'utente creatore della segnalazione devono coincidere
        if (requestingUser.getId()!=reportUser.getId())
            throw new UserNotValidException("Solo l'utente che ha creato la segnalazione può modificarla!");
    }


    /**
     * Metodo usato per verificare che l'utente richiedente elimini solo il proprio account e non quello di altri utenti
     * @throws UserNotValidException
     */
    public void validateUserDelete(Long userId) throws UserNotValidException {

        // Ogni utente può eliminare solo il proprio account
        // Utente richiedente
        UserRTO requestingUser = (UserRTO) userService
                .getUserRTO(
                        this.jwtTokenUtil.extractIdUser
                                (this.jwtTokenFilter.getJwtTokenUtil().extractEmail
                                        (this.jwtTokenFilter.getTokenJwt())
                                )
                )
                .getBody();
        // L'utente richiedente e l'utente da eliminare devono coincidere
        if (requestingUser.getId() != userId)
            throw new UserNotValidException("Non puoi modificare l'account di qualcun altro!");
    }

}
