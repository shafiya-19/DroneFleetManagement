package com.example.dronefleetmanagement.viewmodel;

import com.example.dronefleetmanagement.model.Drone;
import com.example.dronefleetmanagement.repository.DroneRepository;

import java.util.List;

public class DroneViewModel {

    private DroneRepository repository;

    public DroneViewModel() {
        repository = new DroneRepository();
    }

    public List<Drone> getDrones() {
        return repository.getDrones();
    }
}