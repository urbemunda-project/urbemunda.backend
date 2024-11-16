package com.urbemunda.dto.rto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class PageRTO {

    private int numberOfPages;
    private List<ReportRTO> reportRTOList;

}
