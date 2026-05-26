package org.example.observable;

import org.example.observer.UserObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneObserverImpl implements NotifyObserver{

    int stock = 0;
    List<UserObserver> objList = new ArrayList<>();

    @Override
    public void addObserver(UserObserver uo) {
        objList.add(uo);
    }

    @Override
    public void removeObserver(UserObserver uo) {
        objList.remove(uo);
    }

    @Override
    public void notifyObservers() {

        for (UserObserver observer : objList) {
            observer.update();
        }

    }

    @Override
    public void setStock(int stockValue) {

        if (stockValue > 0 && getCurrentStock() == 0) {
            stock += stockValue;
            notifyObservers();
            return;
        }

        stock += stockValue;

    }

    @Override
    public int getCurrentStock() {
        return stock;
    }
}
