package com.urbemunda.service.serviceImpl;

import com.urbemunda.entity.TrashType;
import com.urbemunda.exception.type.TrashTypeAlreadyExistsException;
import com.urbemunda.exception.type.TrashTypeNotFoundException;
import com.urbemunda.repository.TrashTypeRepository;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.TrashTypeRTO;
import com.urbemunda.service.TrashTypeService;
import com.urbemunda.dto.to.TrashTypeTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TrashTypeServiceImpl implements TrashTypeService {


    @Autowired
    private TrashTypeRepository trashTypeRepository;


    // Aggiunge una Tipologia rifiuto al Database
    public BaseResponseRTO postTrashType(TrashTypeTO trashTypeTO) throws TrashTypeAlreadyExistsException {

        TrashType alreadyExistingTrashType = this.trashTypeRepository.findTrashType(trashTypeTO.getType());

        if (alreadyExistingTrashType != null)
            throw new TrashTypeAlreadyExistsException("Tipologia rifiuto già esistente ");

        this.trashTypeRepository.save(new TrashType(trashTypeTO.getType()));

        TrashTypeRTO newType = this.trashTypeRepository.findTrashTypeRTO(trashTypeTO.getType());
        return new BaseResponseRTO( newType, null);

    }

    // Prende una Tipologia rifiuto dal Database tramite l'id
    public TrashType getTrashType(Long trashTypeId){

        return this.trashTypeRepository.findTrashType(trashTypeId);

    }

    // Prende una Tipologia rifiuto dal database tramite la stringa Tipologia rifiuto
    public TrashType getTrashType(String trashType) throws TrashTypeNotFoundException {

        TrashType trashType1 = this.trashTypeRepository.findTrashType(trashType);

        if (trashType1==null)
            throw new TrashTypeNotFoundException("Tipologia rifiuto non trovata ");

        return trashType1;

    }

    // Prende Tipologia rifiuto (RTO) dal Database tramite l'id
    public BaseResponseRTO getTrashTypeRTO(Long trashTypeId) throws TrashTypeNotFoundException {

        TrashTypeRTO trashTypeRTO = this.trashTypeRepository.findTrashTypeRTO(trashTypeId);

        if (trashTypeRTO==null)
            throw new TrashTypeNotFoundException("Tipologia rifiuto non trovata ");

        return new BaseResponseRTO(trashTypeRTO, null);

    }

    // Prende tutte le Tipologie Rifiuto dal Database
    public BaseResponseRTO getTrashTypeRTO() throws TrashTypeNotFoundException{

        List<TrashTypeRTO> trashTypeRTOList = this.trashTypeRepository.findTrashTypeRTO();

        if (trashTypeRTOList.isEmpty())
            throw new TrashTypeNotFoundException("Nessuna tipologia di rifiuto trovata ");

        return new BaseResponseRTO(trashTypeRTOList, null);

    }

    // Aggiorna una Tipologia rifiuto nel Database
    public BaseResponseRTO updateTrashType(Long trashTypeId, TrashTypeTO trashTypeTO) throws TrashTypeNotFoundException, TrashTypeAlreadyExistsException {

        TrashType typeToUpdate = this.trashTypeRepository.findTrashType(trashTypeId);
        TrashType alreadyExistingType = this.trashTypeRepository.findTrashType(trashTypeTO.getType());

        if (typeToUpdate==null)
            throw new TrashTypeNotFoundException("Tipologia di rifiuto non trovata ");
        if (alreadyExistingType!=null)
            throw new TrashTypeAlreadyExistsException("Tipologia di rifiuto già esistente ");

        typeToUpdate.setType(trashTypeTO.getType());
        trashTypeRepository.save(typeToUpdate);

        TrashTypeRTO trashTypeRTO = this.trashTypeRepository.findTrashTypeRTO(trashTypeId);
        return new BaseResponseRTO(trashTypeRTO, null);

    }

    // Elimina una Tipologia rifiuto dal Database
    public BaseResponseRTO deleteTrashType(Long trashTypeId) throws TrashTypeNotFoundException{

        TrashTypeRTO trashTypeToDelete = this.trashTypeRepository.findTrashTypeRTO(trashTypeId);

        if (trashTypeToDelete==null)
            throw new TrashTypeNotFoundException("Tipologia di rifiuto non trovata ");

        this.trashTypeRepository.deleteById(trashTypeId);

        return new BaseResponseRTO(trashTypeToDelete, null);

    }

}
