DCIT 201 Assignment 1 (Question 2 — Inheritance) — Pamela Bonsu SaamahOsei (22439571)
Repo: https://github.com//dcit201-assignment1-java

Run: cd q2-inheritance && javac Vehicle.java Trotro.java Taxi.java IntercityBus.java VipBus.java VehicleTest.java && java -cp . VehicleTest

Output:
Reg: GR-1234-24 | Capacity: 15 | Type: Trotro | Route: Circle - Madina | 20km Fare: GHS 18.50
Reg: GW-4021-25 | Capacity: 4 | Type: Taxi | A/C: Yes | 20km Fare: GHS 42.00
Reg: GC-8820-24 | Capacity: 49 | Type: Intercity Bus | Company: STC | 20km Fare: GHS 45.00
Reg: GT-9910-26 | Capacity: 35 | Type: Intercity Bus | Company: VIP Jeoun | VIP Wi-Fi: Yes | 20km Fare: GHS 75.00

Notes: Vehicle centralizes shared fields, validation, and base fare logic; Trotro, Taxi, IntercityBus, and VipBus inherit from it and override details and fare calculations.

AI use: Used Gemini to fix compile errors, check PowerShell commands, and draft this README; I reviewed and tested all code myself.
