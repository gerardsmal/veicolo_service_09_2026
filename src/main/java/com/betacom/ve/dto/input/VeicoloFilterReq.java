package com.betacom.ve.dto.input;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@Builder
@ToString
public class VeicoloFilterReq {

	private Integer id;
    private Integer tipo;
    private Integer categoria;
    private Integer alimentazione;
    private Integer colore;
    private Integer marca;
    private String targa;
    private Integer porte;
}
