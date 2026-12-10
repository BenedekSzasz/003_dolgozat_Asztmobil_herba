/*
* File: HerbaRepository.java
* Author: Szász Benedek
* Copyright: 2026, Szász Benedek
* Group: Szoft II-N
* Date: 2026-12-10
* Github: https://github.com/BenedekSzasz
* Licenc: MIT
*/

package com.example;

import java.util.ArrayList;
import java.util.List;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;

public class HerbaRepository implements Repository<Herba> {

    String url = "http://localhost:8000/api/herbs";

    @Override
    public List<Herba> findAll() {
        ResClient client = new ResClient();
        String json = client.get(url);
        HerbaResponse response = ResConvert.toObject(json, HerbaResponse.class);
        if (response.success) {
            return response.data;
        }
        return new ArrayList<>();
    }
    
}
