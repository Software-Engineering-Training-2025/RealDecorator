package org.example.service.decorator;

import org.example.service.CachedUserData;
import org.example.service.DataService;

public class CacheDataService extends DataServiceDecorator{
    private final CachedUserData cachedUserData = new CachedUserData();

    public CacheDataService(DataService dataService) {
        super(dataService);
    }

    @Override
    public String getData(String id) {
        String cachedData = cachedUserData.getDataFromCache(id);
        if(cachedData != null){
            return cachedData;
        }
        String result = wrapper.getData(id);
        cachedUserData.putIdInCache(id, result);
        return result;
    }
}
