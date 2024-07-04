package com.incar.fleet.service;

public record PointRes(double distance, int timeInSeconds) {


    public static PointRes get(double lng1, double lat1, double lng2, double lat2) {
        //todo
        return null;
    }
}

