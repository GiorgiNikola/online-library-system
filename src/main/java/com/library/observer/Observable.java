package com.library.observer;

import com.library.domain.LibraryUser;

import java.util.ArrayList;
import java.util.List;

public class Observable {
    private List<Observer> observers;

    public void addObserver(Observer observer) {
        if (observers == null) {
            observers = new ArrayList<>();
        }
        observers.add(observer);
    }

    public void notifyObservers(String message) {
        observers.forEach(o -> o.update(message));
    }
}
