package com.urbemunda.dto.to;

import jakarta.validation.constraints.NotEmpty;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class TrashSizeTO {

    @NotEmpty(message="Inserire dimensione rifiuto.")
    private String size;

}
