/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.relatedratessimulator;

/**
 *
 * @author rlphn
 */
public final class RelatedRatesSimulator {
   
    private double initialRadius;
    private double drDt; 

    private double tankRadius;
    private double tankHeight;
    private double initialWaterH;
    private double inflowRate;

    public RelatedRatesSimulator() {
        this(1.0, 0.25, 3.0, 6.0, 1.0, 0.5);
    }

    public RelatedRatesSimulator(double initialRadius, double drDt,
                                 double tankRadius, double tankHeight,
                                 double initialWaterH, double inflowRate) {
        setInitialRadius(initialRadius);
        setDrDt(drDt);
        setTankRadius(tankRadius);
        setTankHeight(tankHeight);
        setInitialWaterH(initialWaterH);
        setInflowRate(inflowRate);
    }

    public void setInitialRadius(double initialRadius) {
        if (initialRadius <= 0) {
            System.out.println("Error: Initial radius must be positive. Defaulting to 1.0 m.");
            this.initialRadius = 1.0;
        } else {
            this.initialRadius = initialRadius;
        }
    }

    public void setDrDt(double drDt) {
        if (drDt < 0) {
            System.out.println("Error: Radial expansion rate (dr/dt) cannot be negative. Defaulting to 0.25 m/s.");
            this.drDt = 0.25;
        } else {
            this.drDt = drDt;
        }
    }

    public void setTankRadius(double tankRadius) {
        if (tankRadius <= 0) {
            System.out.println("Error: Tank radius must be positive. Defaulting to 3.0 m.");
            this.tankRadius = 3.0;
        } else {
            this.tankRadius = tankRadius;
        }
    }

    public void setTankHeight(double tankHeight) {
        if (tankHeight <= 0) {
            System.out.println("Error: Tank height must be positive. Defaulting to 6.0 m.");
            this.tankHeight = 6.0;
        } else {
            this.tankHeight = tankHeight;
        }
    }

    public void setInitialWaterH(double initialWaterH) {
        if (initialWaterH < 0 || initialWaterH > this.tankHeight) {
            System.out.printf("Error: Initial water height must be between 0 and %.2f m. Defaulting to 0.5 m.%n",
                    this.tankHeight);
            this.initialWaterH = Math.min(0.5, this.tankHeight);
        } else {
            this.initialWaterH = initialWaterH;
        }
    }

    public void setInflowRate(double inflowRate) {
        if (inflowRate < 0) {
            System.out.println("Error: Inflow rate (dV/dt) cannot be negative. Defaulting to 0.5 m^3/s.");
            this.inflowRate = 0.5;
        } else {
            this.inflowRate = inflowRate;
        }
    }

    public double getInitialRadius() { return initialRadius; }
    public double getDrDt() { return drDt; }
    public double getTankRadius() { return tankRadius; }
    public double getTankHeight() { return tankHeight; }
    public double getInitialWaterH() { return initialWaterH; }
    public double getInflowRate() { return inflowRate; }

    public double getSphereRadiusAt(double t) {
        return initialRadius + drDt * Math.max(0, t);
    }

    public double getSphereVolumeRateAt(double t) {
        double r = getSphereRadiusAt(t);
        return 4.0 * Math.PI * r * r * drDt;
    }

    public double getSphereAreaRateAt(double t) {
        double r = getSphereRadiusAt(t);
        return 8.0 * Math.PI * r * drDt;
    }

    public double getMaxTankVolume() {
        return (1.0 / 3.0) * Math.PI * tankRadius * tankRadius * tankHeight;
    }

    public double getWaterVolumeAt(double t) {
        double ratio = tankRadius / tankHeight;
        double initialVolume = (1.0 / 3.0) * Math.PI * ratio * ratio * Math.pow(initialWaterH, 3);
        double currentVolume = initialVolume + inflowRate * Math.max(0, t);
        return Math.min(currentVolume, getMaxTankVolume());
    }

    public double getWaterHeightAt(double t) {
        double ratio = tankRadius / tankHeight;
        double v = getWaterVolumeAt(t);
        if (v <= 0) {
            return 0.0;
        }
        return Math.cbrt((3.0 * v) / (Math.PI * ratio * ratio));
    }

    public double getWaterLevelRateAt(double t) {
        double h = getWaterHeightAt(t);
        if (h <= 0 || getWaterVolumeAt(t) >= getMaxTankVolume()) {
            return 0.0;
        }
        double ratio = tankRadius / tankHeight;
        return inflowRate / (Math.PI * ratio * ratio * h * h);
    }
}
