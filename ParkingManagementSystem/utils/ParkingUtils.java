package com.parking.utils;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class ParkingUtils {
    
    public static double calculateParkingFee(LocalDateTime entryTime, LocalDateTime exitTime, String vehicleType) {
        long hours = ChronoUnit.HOURS.between(entryTime, exitTime);
        double hourlyRate = getHourlyRate(vehicleType);
        return hours * hourlyRate;
    }
    
    private static double getHourlyRate(String vehicleType) {
        switch (vehicleType.toUpperCase()) {
            case "CAR":
                return 2.0;
            case "BIKE":
                return 1.0;
            case "TRUCK":
                return 5.0;
            default:
                return 2.0;
        }
    }
    
    public static boolean isValidVehicleType(String vehicleType) {
        return vehicleType != null && 
               (vehicleType.equalsIgnoreCase("CAR") || 
                vehicleType.equalsIgnoreCase("BIKE") || 
                vehicleType.equalsIgnoreCase("TRUCK"));
    }
    
    public static boolean isValidVehicleNumber(String vehicleNumber) {
        return vehicleNumber != null && !vehicleNumber.trim().isEmpty();
    }
    
    public static String formatTime(LocalDateTime dateTime) {
        return dateTime.toString().replace("T", " ");
    }
}
