package com.urbemunda.repository;

import com.urbemunda.entity.TrashType;
import com.urbemunda.dto.rto.TrashTypeRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrashTypeRepository extends JpaRepository<TrashType,Long> {

    // Query per prendere una Tipologia Rifiuto con l'id della Tipologia Rifiuto
    @Query( "SELECT t " +
            "FROM TrashType t " +
            "WHERE t.id = :id")
    TrashType findTrashType(@Param("id") Long trashTypeId);

    // Query per prendere una Tipologia Rifiuto con la stringa della Tipologia Rifiuto
    @Query( "SELECT t " +
            "FROM TrashType t " +
            "WHERE t.type = :type")
    TrashType findTrashType(@Param("type") String type);

    // Query per prendere una Tipologia Rifiuto (RTO) con l'id della Tipologia Rifiuto
    @Query( "SELECT new com.urbemunda.dto.rto.TrashTypeRTO(t.type) " +
            "FROM TrashType t " +
            "WHERE t.id = :id")
    TrashTypeRTO findTrashTypeRTO(@Param("id") Long trashTypeId);

    // Query per prendere tutte le Tipologie Rifiuto (RTO)
    @Query( "SELECT new com.urbemunda.dto.rto.TrashTypeRTO(t.type) " +
            "FROM TrashType t")
    List<TrashTypeRTO> findTrashTypeRTO();

    // Query per prendere una Tipologia Rifiuto (RTO) con la stringa della Tipologia Rifiuto
    @Query( "SELECT new com.urbemunda.dto.rto.TrashTypeRTO(t.type) " +
            "FROM TrashType t " +
            "WHERE t.type = :type")
    TrashTypeRTO findTrashTypeRTO(@Param("type") String type);


}
