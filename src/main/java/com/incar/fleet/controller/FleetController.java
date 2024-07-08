package com.incar.fleet.controller;

import com.incar.base.result.Result;
import com.incar.base.util.JsonUtil;
import com.incar.fleet.bean.ConfigBean;
import com.incar.fleet.bean.GeoCoordinateBean;
import com.incar.fleet.bean.TestBean;
import com.incar.fleet.bean.VehicleRouteParamBean;
import com.incar.fleet.service.FleetService;
import com.incar.fleet.service.PointRes;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Date;
import java.util.List;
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
    public Result<String> getDistanceAndTime(@RequestBody GeoCoordinateBean geoCoordinate) throws IOException {
        PointRes pointRes = PointRes.get(geoCoordinate.getStartLongitude(),
                geoCoordinate.getStartLatitude(),
                geoCoordinate.getEndLongitude(),
                geoCoordinate.getEndLatitude());

        if (Objects.isNull(pointRes)) {
            return Result.fail("获取两点坐标之间的里程和耗时失败");
        }
        return Result.success(JsonUtil.toJson(pointRes));
    }

    @RequestMapping(value = "/vehicleRoute", method = RequestMethod.POST)
    @Operation(summary = "车辆路线规划")
    @ApiResponse(responseCode = "200", description = "")
    public Result<ConfigBean> vehicleRoute(@RequestBody VehicleRouteParamBean vehicleRouteParamBean) {
        return Result.success(fleetService.vehicleRoute(vehicleRouteParamBean));
    }

    @RequestMapping(value = "/addConfig", method = RequestMethod.POST)
    @Operation(summary = "新增配置")
    @ApiResponse(responseCode = "200", description = "")
    public Result<?> addConfig(@RequestBody ConfigBean config) {
        fleetService.addConfig(config);
        return Result.success();
    }

    @RequestMapping(value = "/deleteConfig", method = RequestMethod.POST)
    @Operation(summary = "删除配置")
    @ApiResponse(responseCode = "200", description = "")
    public Result<?> deleteConfig(@RequestParam @Parameter(description = "配置名称") String name) {
        fleetService.deleteConfig(name);
        return Result.success();
    }

    @RequestMapping(value = "/listConfig", method = RequestMethod.GET)
    @Operation(summary = "获取所有配置")
    @ApiResponse(responseCode = "200", description = "所有配置信息")
    public Result<List<ConfigBean>> listConfig() {
        return Result.success(fleetService.listConfig());
    }

    @RequestMapping(value = "/listTest", method = RequestMethod.GET)
    @Operation(summary = "测试查询")
    @ApiResponse(responseCode = "200", description = "")
    public Result<List<TestBean>> listTest() {
        return Result.success(fleetService.listTest());
    }

}
