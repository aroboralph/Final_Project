/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.relatedratessimulator;

/**
 *
 * @author rlphn
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("=== Related Rates: Expanding Sphere & Conical Tank Simulator ===");
        System.out.println("1. Run with Default Parameters");
        System.out.println("2. Enter Custom Parameters");
        System.out.print("Select option (1 or 2): ");
        int choice = scan.nextInt();

        RelatedRatesSimulator sim;
        if (choice == 2) {
            System.out.println("\n-- Expanding Sphere Inputs --");
            System.out.print("Initial radius r0 (m): ");
            double r0 = scan.nextDouble();
            System.out.print("Radial expansion rate dr/dt (m/s): ");
            double drDt = scan.nextDouble();

            System.out.println("\n-- Conical Tank Inputs --");
            System.out.print("Tank top radius R (m): ");
            double tankR = scan.nextDouble();
            System.out.print("Tank total height H (m): ");
            double tankH = scan.nextDouble();
            System.out.print("Initial water height h0 (m): ");
            double h0 = scan.nextDouble();
            System.out.print("Water inflow rate dV/dt (m^3/s): ");
            double inflow = scan.nextDouble();

            sim = new RelatedRatesSimulator(r0, drDt, tankR, tankH, h0, inflow);
        } else {
            sim = new RelatedRatesSimulator();
        }

        System.out.print("\nEnter number of time intervals to simulate: ");
        int steps = scan.nextInt();
        System.out.print("Enter time step dt (s): ");
        double dt = scan.nextDouble();

        if (steps <= 0 || dt <= 0) {
            System.out.println("Invalid sweep settings. Defaulting to 10 steps of 1.0 s.");
            steps = 10;
            dt = 1.0;
        }

        // Parametric sweep using an array and loop
        double[] timePoints = new double[steps + 1];
        for (int i = 0; i <= steps; i++) {
            timePoints[i] = i * dt;
        }

        System.out.println("\n----------------------------------------------------------------------------------------");
        System.out.printf("%-8s | %-10s | %-12s | %-12s | %-10s | %-12s%n",
                "Time (s)", "r(t) (m)", "dV/dt (m3/s)", "dA/dt (m2/s)", "h(t) (m)", "dh/dt (m/s)");
        System.out.println("----------------------------------------------------------------------------------------");

        for (double t : timePoints) {
            double r = sim.getSphereRadiusAt(t);
            double dvDt = sim.getSphereVolumeRateAt(t);
            double daDt = sim.getSphereAreaRateAt(t);
            double h = sim.getWaterHeightAt(t);
            double dhDt = sim.getWaterLevelRateAt(t);

            System.out.printf("%-8.2f | %-10.3f | %-12.3f | %-12.3f | %-10.3f | %-12.4f%n",
                    t, r, dvDt, daDt, h, dhDt);
        }

        System.out.println("----------------------------------------------------------------------------------------");
        System.out.printf("Note: Max Conical Tank Volume = %.2f m^3 (dh/dt becomes 0.0000 once full).%n",
                sim.getMaxTankVolume());

        scan.close();
    }
}
