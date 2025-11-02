package com.smartenergy.devices;

import com.smartenergy.constants.Constants;
import com.smartenergy.observer.IObserver;

public class SmartDisplay implements IObserver {
    @Override
    public void update(double energyLevel) {
        System.out.println(Constants.DISPLAY_STATUS + energyLevel + "%");
    }
}
