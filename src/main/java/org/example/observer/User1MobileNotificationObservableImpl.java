package org.example.observer;

import org.example.observable.NotifyObserver;

public class User1MobileNotificationObservableImpl implements UserObserver {

    NotifyObserver notifyObserver ;//if we need some value from Observer like current stock value
    int mobileNo;

    public User1MobileNotificationObservableImpl(NotifyObserver notifyObserver, int mobileNo) {
        this.notifyObserver = notifyObserver;
        this.mobileNo = mobileNo;
    }

    @Override
    public void update() {
        System.out.println("Sending an sms to " + mobileNo + " : There are total of " + notifyObserver.getCurrentStock() + " available only. Hurry up!");
    }
}