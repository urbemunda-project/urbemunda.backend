package com.urbemunda.repository;

import com.urbemunda.entity.User;
import com.urbemunda.dto.rto.UserRTO;
import com.urbemunda.dto.rto.UserRankingRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    // Query per prendere un Utente con l'id dell'utente
    @Query( "SELECT u " +
            "FROM User u " +
            "WHERE id = :userId")
    User findUser(@Param("userId") Long userId);

    // Query per prendere un Utente (RTO) con l'id dell'utente
    @Query( "SELECT new com.urbemunda.dto.rto.UserRTO(u.id, u.cf, u.name, u.surname, u.birth, u.email, u.admin) " +
            "FROM User u " +
            "WHERE u.id = :userId")
    UserRTO findUserRTO(@Param("userId") Long userId);

    // Query per prendere l'Utente (RTO) che ha creato la segnalazione (tramite id segnalazione)
    @Query( "SELECT new com.urbemunda.dto.rto.UserRTO(u.id, u.cf, u.name, u.surname, u.birth, u.email, u.admin) " +
            "FROM Report r JOIN r.user u " +
            "WHERE r.id= :reportId")
    UserRTO findUserRTOReport(@Param("reportId") Long reportId);

    // Query per prendere tutti gli Utenti (RTO)
    @Query( "SELECT new com.urbemunda.dto.rto.UserRTO(u.id, u.cf, u.name, u.surname, u.birth, u.email, u.admin) " +
            "FROM User u")
    List<UserRTO> findUserRTO();

    // Query per prendere gli Utenti (RTO) che hanno una email o un codice fiscale preciso
    @Query("SELECT new com.urbemunda.dto.rto.UserRTO(u.id, u.cf, u.name, u.surname, u.birth, u.email, u.admin) " +
           "FROM User u " +
            "WHERE u.cf = :userCf OR u.email = :userEmail")
    List<UserRTO> findUserRTOByCForEmail(@Param("userCf")  String userCf, @Param("userEmail") String userEmail);

    // Query per prendere un Utente con l'email
    @Query( "SELECT u " +
            "FROM User u " +
            "WHERE email = :userEmail")
    User findUserByEmail(@Param("userEmail")String userEmail);

    // Query per prendere l'id di un utente tramite l'email
    @Query("SELECT id " +
            "FROM User u " +
            "WHERE email = :userEmail")
    Long findIdUserByEmail(@Param("userEmail")String userEmail);

    // Query per prendere un Utente (RTO) con l'email
    @Query( "SELECT new com.urbemunda.dto.rto.UserRTO(u.id, u.cf, u.name, u.surname, u.birth, u.email, u.admin) " +
            "FROM User u " +
            "WHERE u.email = :email")
    UserRTO findUserRTOByEmail(@Param("email") String email);

    // Query per prendere il ranking utenti: più in alto quelli con più segnalazioni effettuate verificate (pulite)
    @Query("SELECT new com.urbemunda.dto.rto.UserRankingRTO(u.name, u.surname, COUNT(r)) " +
            "FROM Report r JOIN r.user u " +
            "WHERE r.state = 1 " +
            "GROUP BY u.id " +
            "ORDER BY COUNT(r) DESC")
    List<UserRankingRTO> findRanking();

}
