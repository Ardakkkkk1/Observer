package com.smartenergy.devices;

import com.smartenergy.constants.Constants;
import com.smartenergy.observer.IObserver;

public class SmartLight implements IObserver {
    @Override
    public void update(double energyLevel) {
        if (energyLevel < Constants.LOW_ENERGY_THRESHOLD) {
            System.out.println(Constants.LIGHT_OFF);
        } else {
            System.out.println(Constants.LIGHT_ON);
        }
    }
}
