package com.globant.brainwaves.commons.dto;

import lombok.Data;

@Data
public class ResponseDTO<T> {

    private T content;
    private String message;
    private int statusCode;


}
