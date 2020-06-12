package com.globant.brainwaves.commons.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PatternFileInfoDTO {

    //public String id;
    public String name;
    public String content;
    public String type;

}
