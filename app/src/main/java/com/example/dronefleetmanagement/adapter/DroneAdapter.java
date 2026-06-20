package com.example.dronefleetmanagement.adapter;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.dronefleetmanagement.R;
import com.example.dronefleetmanagement.model.Drone;

import java.util.List;

public class DroneAdapter extends RecyclerView.Adapter<DroneAdapter.DroneViewHolder> {

    private final List<Drone> droneList;

    public DroneAdapter(List<Drone> droneList) {
        this.droneList = droneList;
    }


    @NonNull
    @Override
    public DroneViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_drone, parent, false);

        return new DroneViewHolder(view);
    }


    @Override
    public void onBindViewHolder(@NonNull DroneViewHolder holder, int position) {

        Drone drone = droneList.get(position);

        holder.txtDroneName.setText(drone.getDroneName());

        holder.txtDroneId.setText(
                "ID: " + drone.getDroneId()
        );

        holder.txtBattery.setText(
                "Battery: " + drone.getBattery() + "%"
        );

        holder.txtStatus.setText(
                "Status: " + drone.getStatus()
        );

        holder.txtLocation.setText(
                "Location: " + drone.getLocation()
        );


        holder.progressBattery.setProgress(drone.getBattery());


        // Battery color
        if(drone.getBattery() > 50){

            holder.progressBattery.setProgressTintList(
                    ColorStateList.valueOf(Color.GREEN)
            );

        }
        else if(drone.getBattery() >= 20){

            holder.progressBattery.setProgressTintList(
                    ColorStateList.valueOf(Color.YELLOW)
            );

        }
        else{

            holder.progressBattery.setProgressTintList(
                    ColorStateList.valueOf(Color.RED)
            );
        }


        // Status color

        if(drone.getStatus().equalsIgnoreCase("Flying")){

            holder.txtStatus.setTextColor(Color.GREEN);

        }
        else if(drone.getStatus().equalsIgnoreCase("Idle")){

            holder.txtStatus.setTextColor(Color.BLUE);

        }
        else{

            holder.txtStatus.setTextColor(Color.MAGENTA);
        }

    }


    @Override
    public int getItemCount() {
        return droneList.size();
    }



    public static class DroneViewHolder extends RecyclerView.ViewHolder {


        TextView txtDroneId;
        TextView txtDroneName;
        TextView txtBattery;
        TextView txtStatus;
        TextView txtLocation;

        ProgressBar progressBattery;



        public DroneViewHolder(@NonNull View itemView) {

            super(itemView);


            txtDroneId =
                    itemView.findViewById(R.id.txtDroneId);

            txtDroneName =
                    itemView.findViewById(R.id.txtDroneName);

            txtBattery =
                    itemView.findViewById(R.id.txtBattery);

            txtStatus =
                    itemView.findViewById(R.id.txtStatus);

            txtLocation =
                    itemView.findViewById(R.id.txtLocation);

            progressBattery =
                    itemView.findViewById(R.id.progressBattery);

        }
    }
}