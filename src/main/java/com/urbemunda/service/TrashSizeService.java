package com.urbemunda.service;

import com.urbemunda.entity.TrashSize;
import com.urbemunda.exception.size.TrashSizeAlreadyExistsException;
import com.urbemunda.exception.size.TrashSizeNotFoundException;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.to.TrashSizeTO;

public interface TrashSizeService {


    /**
     * Aggiunge una Dimensione rifiuto al database
     */
    BaseResponseRTO postTrashSize(TrashSizeTO trashSizeTO) throws TrashSizeAlreadyExistsException;

    /**
     * Prende una Dimensione rifiuto dal database tramite Id
     */
    TrashSize getTrashSize(Long trashSizeId);

    /**
     * Prende una Dimensione rifiuto (RTO) dal Database tramite la stringa Dimensione rifiuto
     */
    BaseResponseRTO getTrashSize(String trashSize) throws TrashSizeNotFoundException;

    /**
     * Prende una Dimensione rifiuto (RTO) dal Database
     */
    BaseResponseRTO getTrashSizeRTO(Long trashSizeId ) throws TrashSizeNotFoundException;

    /**
     * Prende tutte le Dimensioni rifiuto dal Database
     */
    BaseResponseRTO getTrashSizeRTO() throws TrashSizeNotFoundException;

    /**
     * Aggiorna una Dimensione rifiuto nel Database
     */
    BaseResponseRTO updateTrashSize(Long trashSizeId, TrashSizeTO trashSizeTO) throws TrashSizeNotFoundException, TrashSizeAlreadyExistsException;

    /**
     * Elimina una Dimensione rifiuto dal Database
     */
    BaseResponseRTO deleteTrashSize(Long trashSizeId) throws TrashSizeNotFoundException;


}
