package com.urbemunda.repository;

import com.urbemunda.entity.TrashSize;
import com.urbemunda.dto.rto.TrashSizeRTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrashSizeRepository extends JpaRepository<TrashSize,Long> {

    // Query per prendere una Dimensione Rifiuto con l'id della Dimensione Rifiuto
    @Query( "SELECT s " +
            "FROM TrashSize s " +
            "WHERE s.id = :id")
    TrashSize findTrashSize(@Param("id") Long idDimensioneRifiuto);

    // Query per prendere una Dimensione Rifiuto con la stringa della Dimensione Rifiuto
    @Query( "SELECT s " +
            "FROM TrashSize s " +
            "WHERE s.size = :trashSize")
    TrashSize findTrashSize(@Param("trashSize") String trashSize);

    // Query per prendere una Dimensione Rifiuto (RTO) con l'id della Dimensione Rifiuto
    @Query( "SELECT new com.urbemunda.dto.rto.TrashSizeRTO(s.size) " +
            "FROM TrashSize s " +
            "WHERE s.id = :id")
    TrashSizeRTO findTrashSizeRTO(@Param("id") Long trashSizeId);

    // Query per prendere tutte le Dimensioni Rifiuto (RTO)
    @Query( "SELECT new com.urbemunda.dto.rto.TrashSizeRTO(s.size) " +
            "FROM TrashSize s ")
    List<TrashSizeRTO> findTrashSizeRTO();

    // Query per prendere una Dimensione Rifiuto (RTO) con la stringa della Dimensione Rifiuto
    @Query( "SELECT new com.urbemunda.dto.rto.TrashSizeRTO(s.size) " +
            "FROM TrashSize s " +
            "WHERE s.size = :trashSize")
    TrashSizeRTO findTrashSizeRTO(String trashSize);
}
