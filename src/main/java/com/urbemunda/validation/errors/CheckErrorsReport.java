package com.urbemunda.validation.errors;

import com.urbemunda.dto.rto.ErrorRTO;
import com.urbemunda.dto.to.ReportTO;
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
 * Classe che verifica la correttezza della segnalazione ricevuta mediante il metodo validate
 */
@NoArgsConstructor
@Getter
@Setter
@Component
public class CheckErrorsReport {

    public List<ErrorRTO> validate(ReportTO reportTO) {

        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        Set<ConstraintViolation<ReportTO>> violations = factory.getValidator().validate(reportTO);

        List<ErrorRTO> errorRTOList = new ArrayList<>();
        for (ConstraintViolation<ReportTO> v : violations){
            ErrorRTO errorRTO = new ErrorRTO(v.getMessage());
            errorRTOList.add(errorRTO);
        }

        return errorRTOList;

    }
}