package com.dyaj.parking.dto.admin;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class GoogleUserInfo {
    private String email;
    private String name;
    private String given_name;
    private String family_name;

    @Override
    public String toString() {
        return "GoogleUserInfo{" +
                "email='" + email + '\'' +
                ", name='" + name + '\'' +
                ", given_name='" + given_name + '\'' +
                ", family_name='" + family_name + '\'' +
                '}';
    }
}
