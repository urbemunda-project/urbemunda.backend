package com.urbemunda.dto.to;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TrashTypeTO {

    @NotEmpty(message="Inserire tipologia rifiuto.")
    private String type;

}
