package org.example.observer;

import org.example.observable.NotifyObserver;

public class User1EmailNotificationObservableImpl implements UserObserver{

    NotifyObserver notifyObserver ;//if we need some value from Observer like current stock value
    String emailId;

    public User1EmailNotificationObservableImpl(NotifyObserver notifyObserver, String emailId) {
        this.notifyObserver = notifyObserver;
        this.emailId = emailId;
    }

    @Override
    public void update() {
        System.out.println("Sending an email to " + emailId + " : There are total of " + notifyObserver.getCurrentStock() + " available only. Hurry up!");
    }
}
