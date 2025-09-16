package org.example.service.decorator;

import org.example.service.DataService;

public class LoggerDataService extends DataServiceDecorator{
    public LoggerDataService(DataService dataService) {
        super(dataService);
    }

    @Override
    public String getData(String id) {
        System.out.println(" getting user id " + id);
        String result = wrapper.getData(id);
        System.out.println(" returned data for user id " + result);
        return result;
    }
}
