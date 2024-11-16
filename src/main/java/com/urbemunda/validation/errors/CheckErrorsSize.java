package com.urbemunda.validation.errors;

import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.dto.to.TrashSizeTO;
import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.ValidatorFactory;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/**
 * Classe che verifica la correttezza della dimensione rifiuto ricevuta mediante il metodo validate
 */
@NoArgsConstructor
@Getter
@Setter
@Component
public class CheckErrorsSize {

    public List<ErrorRTO> validate(TrashSizeTO trashSizeTO){

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Set<ConstraintViolation<TrashSizeTO>> violation = factory.getValidator().validate(trashSizeTO);

        List<ErrorRTO> errorRTOList = new ArrayList<>();
        for (ConstraintViolation<TrashSizeTO> v : violation){
            ErrorRTO errorRTO = new ErrorRTO(v.getMessage());
            errorRTOList.add(errorRTO);
        }

        return errorRTOList;
    }

}