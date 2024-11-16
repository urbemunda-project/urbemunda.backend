package com.urbemunda.service.serviceImpl;

import com.urbemunda.entity.User;
import com.urbemunda.exception.user.UserAlreadyExistsException;
import com.urbemunda.exception.user.UserNotFoundException;
import com.urbemunda.exception.report.ReportNotFoundException;
import com.urbemunda.repository.UserRepository;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.UserRTO;
import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.dto.rto.UserRankingRTO;
import com.urbemunda.service.UserService;
import com.urbemunda.dto.to.UserTO;
import com.urbemunda.dto.to.UserUpdateTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class UserServiceImpl implements UserService, UserDetailsService {


    @Autowired
    private UserRepository userRepository;


    // Aggiunge un utente al Database
    public BaseResponseRTO postUser(UserTO userTO) throws UserAlreadyExistsException {

        // Cerca nel database un utente con la stessa email o lo stesso CF
        List<UserRTO> alreadyExistingUser = this.userRepository.findUserRTOByCForEmail(userTO.getCf(), userTO.getEmail());

        // Se ne trova, lancia l'eccezione
        if (!alreadyExistingUser.isEmpty())
            throw new UserAlreadyExistsException("Utente già esistente ");

        this.userRepository.save(new User(
                userTO.getCf(),
                userTO.getName(),
                userTO.getSurname(),
                userTO.getEmail(),
                userTO.getBirth(),
                passwordEncoder().encode(userTO.getPassword()),
                userTO.isAdmin()
        ));

        UserRTO newUserRTO = this.userRepository.findUserRTOByEmail(userTO.getEmail());

        return new BaseResponseRTO(newUserRTO, null);

    }

    // Prende un Utente dal Database
    public User getUser(Long userId) throws UsernameNotFoundException{

        if(this.userRepository.findUserRTO(userId) == null) {
            throw new UserNotFoundException("L'utente è inesistente ");
        }

        return this.userRepository.findUser(userId);

    }

    // Prende un Utente (RTO) dal Database tramite il suo id
    public BaseResponseRTO getUserRTO(Long userId) throws UsernameNotFoundException {

        UserRTO userRTO = this.userRepository.findUserRTO(userId);

        if( userRTO == null) {
            throw new UserNotFoundException("L'utente è inesistente ");
        }

        return new BaseResponseRTO( userRTO, null );

    }

    // Prende un Utente dal Database tramite l'email
    public User getUser(String email) {

        return this.userRepository.findUserByEmail(email);

    }

    // Prende l'id dell'Utente tramite l'email
    public Long getIdUser(String email){

        return this.userRepository.findIdUserByEmail(email);

    }

    // Prende tutti gli Utenti (RTO) dal Database
    public BaseResponseRTO getUserRTO() throws UserNotFoundException{

        List<UserRTO> userRTOList = this.userRepository.findUserRTO();

        if (userRTOList.isEmpty())
            throw new UserNotFoundException("Nessun utente trovato ");

        return new BaseResponseRTO(userRTOList, null);

    }

    //  Prende l'Utente (RTO) che ha creato una segnalazione
    public BaseResponseRTO getUserRTOReport(Long reportId) throws ReportNotFoundException {

        UserRTO userRTO = this.userRepository.findUserRTOReport(reportId);

        if (userRTO==null)
            throw new ReportNotFoundException("Segnalazione non trovata ");

        return new BaseResponseRTO(this.userRepository.findUserRTOReport(reportId), null);

    }

    // Prende il ranking degli utenti
    public BaseResponseRTO getRanking() throws ReportNotFoundException {

        List<UserRankingRTO> ranking = this.userRepository.findRanking();

        if (ranking.isEmpty())
            throw new ReportNotFoundException("Nessuna segnalazione è stata verificata. Gli operatori ecologici devono darsi una mossa ");

        return new BaseResponseRTO(ranking, null);

    }

    // Aggiorna un Utente nel Database
    public BaseResponseRTO updateUser(Long userId, UserUpdateTO userTO) throws UserNotFoundException{

        User userToUpdate = this.userRepository.findUser(userId);

        if (userToUpdate==null)
            throw new UserNotFoundException("L'utente da modificare non esiste ");

        userToUpdate.setCf(userTO.getCf());
        userToUpdate.setName(userTO.getName());
        userToUpdate.setSurname(userTO.getSurname());
        userToUpdate.setBirth(userTO.getBirth());
        userRepository.save(userToUpdate);

        UserRTO userRTO = this.userRepository.findUserRTO(userId);
        return new BaseResponseRTO(userRTO, null);

    }

    // Elimina un Utente dal Database
    public BaseResponseRTO deleteUser(Long userId) throws UserNotFoundException{

        UserRTO userToDelete = this.userRepository.findUserRTO(userId);

        if (userToDelete==null)
            throw new UserNotFoundException("Utente non trovato ");

        this.userRepository.deleteById(userId);

        return new BaseResponseRTO(userToDelete, null);

    }


    // Metodo che ci fornisce l'Utente per l'autenticazione
    @Override
    public UserDetailsImpl loadUserByUsername(String email) throws UsernameNotFoundException {
        
        User user = this.userRepository.findUserByEmail(email);

        if (user != null){
            return new UserDetailsImpl(user);
        }else{
            throw new UsernameNotFoundException("Not found: " + email);
        }

    }

    @Bean
    // Serve per non conservare la password come una stringa nel database
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
