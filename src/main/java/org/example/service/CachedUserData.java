package org.example.service;

import java.util.HashMap;
import java.util.Map;

public class CachedUserData {
    private Map<String, String> cachedData = new HashMap<>();

    public String getDataFromCache(String id){
        if(cachedData.containsKey(id)){
            cachedData.get(id);
        }
        return null;
    }
    public void putIdInCache(String id, String data){
        cachedData.put(id, data);
    }
}
