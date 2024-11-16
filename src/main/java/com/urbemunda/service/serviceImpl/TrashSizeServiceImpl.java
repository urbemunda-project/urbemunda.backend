package com.urbemunda.service.serviceImpl;

import com.urbemunda.entity.TrashSize;
import com.urbemunda.exception.size.TrashSizeAlreadyExistsException;
import com.urbemunda.exception.size.TrashSizeNotFoundException;
import com.urbemunda.repository.TrashSizeRepository;
import com.urbemunda.dto.rto.BaseResponseRTO;
import com.urbemunda.dto.rto.TrashSizeRTO;
import com.urbemunda.service.TrashSizeService;
import com.urbemunda.dto.to.TrashSizeTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class TrashSizeServiceImpl implements TrashSizeService {


    @Autowired
    private TrashSizeRepository trashSizeRepository;


    // Aggiunge una Dimensione rifiuto al database
    public BaseResponseRTO postTrashSize(TrashSizeTO trashSizeTO) throws TrashSizeAlreadyExistsException {

        TrashSize alreadyExistingTrashSize = this.trashSizeRepository.findTrashSize(trashSizeTO.getSize());

        if (alreadyExistingTrashSize!=null)
            throw new TrashSizeAlreadyExistsException("Dimensione rifiuto già esistente ");

        this.trashSizeRepository.save(new TrashSize(trashSizeTO.getSize()));
        TrashSizeRTO trashSizeRTO = this.trashSizeRepository.findTrashSizeRTO(trashSizeTO.getSize());

        return new BaseResponseRTO(trashSizeRTO, null);

    }

    // Prende una Dimensione rifiuto dal database tramite Id
    public TrashSize getTrashSize(Long trashSizeId){

        return this.trashSizeRepository.findTrashSize(trashSizeId);

    }

    // Prende una Dimensione rifiuto (RTO) dal Database tramite la stringa Dimensione rifiuto
    public BaseResponseRTO getTrashSize(String trashSize) throws TrashSizeNotFoundException {

        TrashSize existingTrashSize = this.trashSizeRepository.findTrashSize(trashSize);
        if (existingTrashSize==null)
            throw new TrashSizeNotFoundException("Dimensione rifiuto non trovata ");
        return new BaseResponseRTO(existingTrashSize, null);

    }

    // Prende una Dimensione rifiuto (RTO) dal Database
    public BaseResponseRTO getTrashSizeRTO(Long trashSizeId) throws TrashSizeNotFoundException {

        TrashSizeRTO trashSizeRTO = this.trashSizeRepository.findTrashSizeRTO(trashSizeId);

        if (trashSizeRTO==null)
            throw new TrashSizeNotFoundException("Dimensione rifiuto non trovata ");

        return new BaseResponseRTO(trashSizeRTO, null);

    }

    // Prende tutte le Dimensioni rifiuto dal Database
    public BaseResponseRTO getTrashSizeRTO() throws TrashSizeNotFoundException {

        List<TrashSizeRTO> trashSizeRTOList = this.trashSizeRepository.findTrashSizeRTO();

        if (trashSizeRTOList.isEmpty())
            throw new TrashSizeNotFoundException("Nessuna dimensione trovata ");

        return new BaseResponseRTO(trashSizeRTOList, null);

    }

    // Aggiorna una Dimensione rifiuto nel Database
    public BaseResponseRTO updateTrashSize(Long trashSizeId, TrashSizeTO trashSizeTO) throws TrashSizeNotFoundException, TrashSizeAlreadyExistsException {

        TrashSize sizeToUpdate = this.trashSizeRepository.findTrashSize(trashSizeId);
        TrashSize alreadyExistingSize = this.trashSizeRepository.findTrashSize(trashSizeTO.getSize());

        if (sizeToUpdate==null)
            throw new TrashSizeNotFoundException("Dimensione rifiuto non trovata ");
        if (alreadyExistingSize!=null)
            throw new TrashSizeAlreadyExistsException("Dimensione rifiuto già esistente ");

        sizeToUpdate.setSize(trashSizeTO.getSize());
        trashSizeRepository.save(sizeToUpdate);
        TrashSizeRTO updatedTrashSizeRTO = trashSizeRepository.findTrashSizeRTO(trashSizeId);

        return new BaseResponseRTO(updatedTrashSizeRTO, null);

    }

    // Elimina una Dimensione rifiuto dal Database
    public BaseResponseRTO deleteTrashSize(Long trashSizeId) throws TrashSizeNotFoundException {

        TrashSizeRTO trashSizeToDeleteRTO = this.trashSizeRepository.findTrashSizeRTO(trashSizeId);

        if (trashSizeToDeleteRTO==null)
            throw new TrashSizeNotFoundException("Dimensione rifiuto non trovata ");

        this.trashSizeRepository.deleteById(trashSizeId);

        return new BaseResponseRTO(trashSizeToDeleteRTO, null);

    }

}
