package com.betacom.ve.rest;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

import com.betacom.ve.dto.output.ResponseDTO;
import com.betacom.ve.exceptions.AcademyException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class UtilitiesClient {

    private final RestClient restClient;

    public UtilitiesClient(
            @Qualifier("gatewayRestClient") 
            RestClient restClient) {

        this.restClient = restClient;
    }

    public Object getImageUrl(String filename) {

        try {
            ResponseEntity<ResponseDTO> response = restClient.get()
                .uri(uriBuilder -> uriBuilder
                    .path("/rest/utilities/public/getUrl")
                    .queryParam("filename", filename)
                    .build()
                )
                .retrieve()
                .toEntity(ResponseDTO.class);
            if (response.getStatusCode().is2xxSuccessful()
                    && response.getBody() != null) {
                return response.getBody().getMsg();
            }
            throw new AcademyException("utente_service_error");

        } catch (HttpClientErrorException e) {
        	log.debug("error {}" , e.getMessage());
        	
            ResponseDTO error = e.getResponseBodyAs(ResponseDTO.class);
            if (error != null && error.getMsg() != null) {
                throw new AcademyException(error.getMsg());
            }
            throw new AcademyException("utente_service_error");
        }
        
    }
}
