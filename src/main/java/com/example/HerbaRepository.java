package com.example;

import java.util.ArrayList;
import java.util.List;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;

public class HerbaRepository implements Repository<Herba> {

    String url = "http://localhost:8000/api/herba";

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
