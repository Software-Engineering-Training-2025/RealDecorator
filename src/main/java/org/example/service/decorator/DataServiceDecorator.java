package org.example.service.decorator;

import org.example.service.DataService;

public abstract class DataServiceDecorator implements DataService {
    protected DataService wrapper;
    public DataServiceDecorator(DataService dataService) {
        wrapper = dataService;
    }
}
