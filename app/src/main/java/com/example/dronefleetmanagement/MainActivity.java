package com.example.dronefleetmanagement;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.dronefleetmanagement.adapter.DroneAdapter;
import com.example.dronefleetmanagement.databinding.ActivityMainBinding;
import com.example.dronefleetmanagement.model.Drone;
import com.example.dronefleetmanagement.viewmodel.DroneViewModel;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        DroneViewModel viewModel = new DroneViewModel();

        List<Drone> droneList = viewModel.getDrones();

        DroneAdapter adapter = new DroneAdapter(droneList);

        binding.recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        binding.recyclerView.setAdapter(adapter);
    }
}