package com.smartenergy.system;

import java.util.ArrayList;
import java.util.List;

import com.smartenergy.observer.IObserver;
import com.smartenergy.observer.ISubject;

public class EnergySystem implements ISubject {
    private final List<IObserver> observers = new ArrayList<>();
    private double energyLevel;

    @Override
    public void addObserver(IObserver observer) {
        observers.add(observer);
    }

    @Override
    public void removeObserver(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (IObserver observer : observers) {
            observer.update(energyLevel);
        }
    }

    public void setEnergyLevel(double energyLevel) {
        this.energyLevel = energyLevel;
        notifyObservers();
    }
}
