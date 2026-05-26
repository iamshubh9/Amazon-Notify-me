package org.example.observable;

import org.example.observer.UserObserver;

import java.util.ArrayList;
import java.util.List;

public interface NotifyObserver {

    void addObserver(UserObserver uo);
    void removeObserver(UserObserver uo);
    void notifyObservers();
    void setStock(int stockValue);
    int getCurrentStock();




}
