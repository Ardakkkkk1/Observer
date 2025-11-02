package com.smartenergy;

import com.smartenergy.devices.*;
import com.smartenergy.system.EnergySystem;

public class Main {
    public static void main(String[] args) {
        EnergySystem system = new EnergySystem();

        system.addObserver(new SmartLight());
        system.addObserver(new SmartHeater());
        system.addObserver(new SmartDisplay());

        System.out.println("=== Energy level: 100% ===");
        system.setEnergyLevel(100.0);

        System.out.println("\n=== Energy level: 20% ===");
        system.setEnergyLevel(20.0);
    }
}
