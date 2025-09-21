package com.dyaj.parking.service;

import com.dyaj.parking.dto.admin.GoogleUserInfo;
import com.dyaj.parking.exception.CustomException;
import com.dyaj.parking.exception.UnAuthorizedException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

@Service
public class GoogleTokenValidator {
    private final RestTemplate restTemplate = new RestTemplate();

    public GoogleUserInfo validateAccessToken(String googleIdToken) throws UnAuthorizedException {
        String url = "https://oauth2.googleapis.com/tokeninfo?id_token=" + googleIdToken;
        try {
            ResponseEntity<GoogleUserInfo> response = restTemplate.getForEntity(url, GoogleUserInfo.class);
            return response.getBody();
        } catch (HttpClientErrorException e) {
            throw new UnAuthorizedException("Invalid or expired Token");
        }
    }

}
