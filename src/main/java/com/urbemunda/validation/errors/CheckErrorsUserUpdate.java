package com.urbemunda.validation.errors;

import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.dto.to.UserUpdateTO;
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
 * Usato per aggiornare l'utente
 */
@NoArgsConstructor
@Getter
@Setter
@Component
public class CheckErrorsUserUpdate {

    public List<ErrorRTO> validate(UserUpdateTO userUpdateTO) {

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Set<ConstraintViolation<UserUpdateTO>> violations = factory.getValidator().validate(userUpdateTO);

        List<ErrorRTO> errorRTOList = new ArrayList<>();
        for (ConstraintViolation<UserUpdateTO> v : violations){
            ErrorRTO errorRTO = new ErrorRTO(v.getMessage());
            errorRTOList.add(errorRTO);
        }

        return errorRTOList;

    }
}