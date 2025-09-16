package org.example.service;

import java.util.Map;
import java.util.logging.Logger;

public class UserDataService implements DataService{
    private Map<String, String> data = Map.of(
            "123", "Mohammed"
            ,"322", "Omar"
    );

    @Override
    public String getData(String id) {
        return data.get(id);
    }
}
//        System.out.println(" getting user id " + id);
//        // check data in Cache
//        String cachedData = cachedUserData.getDataFromCache(id);
//        if(cachedData != null){
//            return cachedData;
//        }
//        // continue from database
//        String result = data.get(id);
//        System.out.println(" returned data for user id " + result);
//        cachedUserData.putIdInCache(id, result);

