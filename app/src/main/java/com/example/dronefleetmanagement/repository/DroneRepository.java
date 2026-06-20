package com.example.dronefleetmanagement.repository;

import com.example.dronefleetmanagement.model.Drone;

import java.util.ArrayList;
import java.util.List;

public class DroneRepository {

    public List<Drone> getDrones() {

        List<Drone> drones = new ArrayList<>();

        drones.add(new Drone(
                "GA-001",
                "Survey Drone",
                85,
                "Flying",
                "Mysore",
                "120m",
                "25km/h",
                "10:20 AM"));

        drones.add(new Drone(
                "GA-002",
                "Spray Drone",
                42,
                "Idle",
                "Mandya",
                "80m",
                "10km/h",
                "10:15 AM"));

        drones.add(new Drone(
                "GA-003",
                "Mapping Drone",
                18,
                "Charging",
                "Bangalore",
                "0m",
                "0km/h",
                "10:10 AM"));

        drones.add(new Drone(
                "GA-004",
                "Inspection Drone",
                67,
                "Flying",
                "Tumkur",
                "100m",
                "20km/h",
                "10:25 AM"));

        drones.add(new Drone(
                "GA-005",
                "Agriculture Drone",
                95,
                "Idle",
                "Hassan",
                "50m",
                "15km/h",
                "10:30 AM"));

        return drones;
    }
}