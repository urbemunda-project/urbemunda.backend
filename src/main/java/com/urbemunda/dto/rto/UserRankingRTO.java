package com.urbemunda.dto.rto;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class UserRankingRTO {

    private String name;
    private String surname;
    private Long reportCount;

}
