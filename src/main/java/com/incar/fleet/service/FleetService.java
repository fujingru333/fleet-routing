package com.incar.fleet.service;

import com.incar.fleet.bean.ConfigBean;
import com.incar.fleet.bean.TestBean;
import com.incar.fleet.bean.VehicleRouteParamBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FleetService {


    @Autowired
    JdbcTemplate jdbcTemplate;

    /**
     * 路线规划
     *
     * @param vehicleRouteParamBean
     * @return
     */
    public ConfigBean vehicleRoute(VehicleRouteParamBean vehicleRouteParamBean) {
        //todo
        return null;
    }

    /**
     * 新增配置
     *
     * @param configBean
     */
    public void addConfig(ConfigBean configBean) {
        //todo
    }

    /**
     * 删除配置
     *
     * @param name 配置名称
     */
    public void deleteConfig(String name) {
        //todo
    }

    /**
     * 查询所有配置
     *
     * @return
     */
    public List<ConfigBean> listConfig() {
        //todo
        return null;
    }

    public List<TestBean> listTest() {
        List<TestBean> list= jdbcTemplate.query("select * from test", new BeanPropertyRowMapper<>(TestBean.class));
        return list;
    }
}
