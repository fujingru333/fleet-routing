package com.incar.fleet.controller;

import com.incar.base.result.Result;
import com.incar.base.util.JsonUtil;
import com.incar.fleet.bean.GeoCoordinateBean;
import com.incar.fleet.service.FleetService;
import com.incar.fleet.service.PointRes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Date;
import java.util.Objects;

@RestController
@RequestMapping("/api/fleet")
public class FleetController {

    @Autowired
    FleetService fleetService;

    @RequestMapping(value = "/serverDate", method = RequestMethod.GET)
    @Operation(summary = "服务器当前时间")
    @ApiResponse(responseCode = "200", description = "时间")
    public Result<String> serverDate() {
        return Result.success("服务当前时间是:" + new Date());
    }

    @RequestMapping(value = "/getDistanceAndTime", method = RequestMethod.POST)
    @Operation(summary = "获取里程和耗时")
    @ApiResponse(responseCode = "200", description = "成功获取两点坐标之间的里程和耗时")
    //@Cacheable(value = "getDistAndtime", keyGenerator = "myKeyGenerator")
    public Result<String> getDistanceAndTime(@RequestBody GeoCoordinateBean geoCoordinate) throws IOException {
        PointRes pointRes = PointRes.get(geoCoordinate.getStartLongitude(),
                                        geoCoordinate.getStartLatitude(),
                                        geoCoordinate.getEndLongitude(),
                                        geoCoordinate.getEndLatitude());

        if(Objects.isNull(pointRes)){
            return Result.fail("获取两点坐标之间的里程和耗时失败");
        }
        return Result.success(JsonUtil.toJson(pointRes));
    }



}
