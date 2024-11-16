package com.urbemunda.service;

import com.urbemunda.entity.TrashType;
import com.urbemunda.exception.type.TrashTypeAlreadyExistsException;
import com.urbemunda.exception.type.TrashTypeNotFoundException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.to.TrashTypeTO;


public interface TrashTypeService {

    /**
     * Aggiunge una Tipologia rifiuto al Database
     */
    BaseResponseRTO postTrashType(TrashTypeTO trashTypeTO) throws TrashTypeAlreadyExistsException;

    /**
     * Prende una Tipologia rifiuto dal Database tramite l'id
     */
    TrashType getTrashType(Long trashTypeId);

    /**
     * Prende una Tipologia rifiuto dal database tramite la stringa Tipologia rifiuto
     */
    TrashType getTrashType(String trashType) throws TrashTypeNotFoundException;

    /**
     * Prende Tipologia rifiuto (RTO) dal Database tramite l'id
     */
    BaseResponseRTO getTrashTypeRTO(Long trashTypeId) throws TrashTypeNotFoundException;

    /**
     * Prende tutte le Tipologie Rifiuto dal Database
     */
    BaseResponseRTO getTrashTypeRTO() throws TrashTypeNotFoundException;

    /**
     * Aggiorna una Tipologia rifiuto nel Database
     */
    BaseResponseRTO updateTrashType(Long trashTypeId, TrashTypeTO trashTypeTO) throws TrashTypeNotFoundException, TrashTypeAlreadyExistsException;

    /**
     * Elimina una Tipologia rifiuto dal Database
     */
    BaseResponseRTO deleteTrashType(Long trashTypeId) throws TrashTypeNotFoundException;


}
