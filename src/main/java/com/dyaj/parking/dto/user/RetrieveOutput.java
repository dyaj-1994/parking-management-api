package com.dyaj.parking.dto.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RetrieveOutput {

    private Boolean isAllowed;

    private String message;

}