package com.incar.fleet.controller;

import com.incar.base.result.Result;
import com.incar.fleet.service.FleetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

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
}
