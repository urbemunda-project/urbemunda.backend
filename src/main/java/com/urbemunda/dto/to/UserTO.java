package com.urbemunda.dto.to;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.urbemunda.validation.constraints.ValidPassword;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserTO {

    @NotEmpty(message = "Inserire il codice fiscale.")
    @Pattern(regexp = "^[A-Z]{6}[0-9]{2}[A-Z][0-9]{2}[A-Z][0-9]{3}[A-Z]$",
            message = "Inserire un codice fiscale valido.")
    private String cf;

    @NotEmpty(message = "Inserire un nome.")
    private String name;

    @NotEmpty(message = "Inserire un cognome.")
    private String surname;

    @Past(message = "La data di nascita non è valida!")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    @NotNull(message = "Inserire una data di nascita.")
    private Date birth;

    @Email(message = "La mail non è valida!")
    private String email;

    @ValidPassword
    private String password;

    private boolean admin;

}
