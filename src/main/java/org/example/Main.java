package org.example;

import org.example.observable.IphoneObserverImpl;
import org.example.observable.NotifyObserver;
import org.example.observer.User1EmailNotificationObservableImpl;
import org.example.observer.User1MobileNotificationObservableImpl;

public class Main {
    public static void main(String[] args) {

        NotifyObserver iphoneObserver = new IphoneObserverImpl();
        iphoneObserver.addObserver(new User1EmailNotificationObservableImpl(iphoneObserver, "a@b.com"));
        iphoneObserver.addObserver(new User1MobileNotificationObservableImpl(iphoneObserver, 999999999));
        iphoneObserver.addObserver(new User1EmailNotificationObservableImpl(iphoneObserver, "d@e.com"));

        iphoneObserver.setStock(10);

    }
}