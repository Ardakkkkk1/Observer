package com.smartenergy.devices;

import com.smartenergy.constants.Constants;
import com.smartenergy.observer.IObserver;

public class SmartHeater implements IObserver {
    @Override
    public void update(double energyLevel) {
        if (energyLevel < Constants.LOW_ENERGY_THRESHOLD) {
            System.out.println(Constants.HEATER_LOW);
        } else {
            System.out.println(Constants.HEATER_NORMAL);
        }
    }
}
