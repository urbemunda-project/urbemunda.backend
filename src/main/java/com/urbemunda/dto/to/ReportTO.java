package com.urbemunda.dto.to;

import jakarta.validation.constraints.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ReportTO {

    @NotEmpty(message = "Inserire una descrizione.")
    @Size(min= 5, max = 50, message = "La descrizione deve essere compresa tra 5 e 50 caratteri!")
    private String description;

    @NotNull(message = "Inserire una latitudine!")
    @Min(value = -90, message = "Inserire una latitudine valida.")
    @Max(value = 90, message = "Inserire una latitudine valida.")
    private double latitude;

    @NotNull(message = "Inserire una longitudine!")
    @Min(value = 0, message = "Inserire una longitudine valida.")
    @Max(value = 180, message = "Inserire una longitudine valida.")
    private double longitude;

    @NotEmpty(message= "Seleziona la tipologia di rifiuto.")
    private String trashType;

    @NotEmpty(message = "Seleziona la dimensione del rifiuto.")
    private String trashSize;

}