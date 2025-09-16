package org.example;

import org.example.service.DataService;
import org.example.service.UserDataService;
import org.example.service.decorator.CacheDataService;
import org.example.service.decorator.DataServiceDecorator;
import org.example.service.decorator.LoggerDataService;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DataService dataService = new UserDataService();
        DataServiceDecorator cachedDataService = new CacheDataService(dataService);
        DataServiceDecorator loggerDataService = new LoggerDataService(cachedDataService);
        System.out.println(loggerDataService.getData("322"));
    }
}