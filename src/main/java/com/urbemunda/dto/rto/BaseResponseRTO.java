package com.urbemunda.dto.rto;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class BaseResponseRTO {

    private Object body;
    private List<ErrorRTO> errorRTOList;

}
