package com.incar.fleet.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GeoCoordinateBean {
    //经度
    private double startLongitude;

    //纬度
    private double startLatitude;

    private double endLongitude;

    private double endLatitude;

    @Override
    public String toString() {
        return "GeoCoordinateBean{" +
                "startLongitude=" + startLongitude +
                ", startLatitude=" + startLatitude +
                ", endLongitude=" + endLongitude +
                ", endLatitude=" + endLatitude +
                '}';
    }
}
