package com.urbemunda.validation.errors;

import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.dto.to.UserTO;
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
 * Classe che verifica la correttezza dei dati dell'utente ricevuti mediante il metodo validate
 * Usato per salvare un nuovo utente
 */
@NoArgsConstructor
@Getter
@Setter
@Component
public class CheckErrorsUser {

    public List<ErrorRTO> validate(UserTO userTO) {

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Set<ConstraintViolation<UserTO>> violations = factory.getValidator().validate(userTO);

        List<ErrorRTO> errorRTOList = new ArrayList<>();
        for (ConstraintViolation<UserTO> v : violations){
            ErrorRTO errorRTO = new ErrorRTO(v.getMessage());
            errorRTOList.add(errorRTO);
        }

        return errorRTOList;

    }
}