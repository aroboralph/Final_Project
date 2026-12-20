# Related Rates: Expanding Sphere & Conical Tank Simulator

## Overview
A Java OOP engineering simulator that models an expanding sphere and an inverted conical water tank, computing `dV/dt`, `dA/dt`, and `dh/dt` across time intervals.

## Core Formulas
- **Expanding Sphere:**
  - $r(t) = r_0 + \frac{dr}{dt} \cdot t$
  - $\frac{dV}{dt} = 4\pi r^2 \frac{dr}{dt}$
  - $\frac{dA}{dt} = 8\pi r \frac{dr}{dt}$
- **Conical Tank (vertex down):**
  - $V = \frac{1}{3}\pi \left(\frac{R}{H}\right)^2 h^3$
  - $\frac{dh}{dt} = \frac{dV/dt}{\pi (R/H)^2 h^2}$

## How to Run
1. Compile both files: `javac RelatedRatesSimulator.java Main.java`
2. Run the driver class: `java Main`

## AI Assistance Disclosure
- **AI-Assisted Parts:** Boilerplate OOP class structure, input validation setters, and `System.out.printf` table formatting.
- **Formula Verification:** Verified derivative calculations manually at $t = 0\text{ s}$ with $r_0 = 1.0\text{ m}, dr/dt = 0.25\text{ m/s}$ ($dV/dt = \pi \approx 3.142\text{ m}^3/\text{s}$, $dA/dt = 2\pi \approx 6.283\text{ m}^2/\text{s}$).
