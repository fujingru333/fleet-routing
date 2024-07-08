package com.incar.base.support_spring_cache;

import com.incar.fleet.bean.GeoCoordinateBean;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.List;


@Configuration
@org.springframework.cache.annotation.CacheConfig(keyGenerator = "myKeyGenerator")
public class CacheConfig {

    @Bean("myKeyGenerator")
    public KeyGenerator myKeyGenerator() {
        KeyGenerator keyGenerator = new KeyGenerator() {
            @Override
            public Object generate(Object target, Method method, Object... params) {
                List<Object> paramsList = Arrays.asList(params);
                Object param = paramsList.get(0);
                if(param instanceof GeoCoordinateBean){
                    GeoCoordinateBean geoCoordinate = (GeoCoordinateBean) param;
                    return geoCoordinate.getStartLatitude()+"_"+geoCoordinate.getStartLongitude()+
                            "_"+geoCoordinate.getEndLatitude()+"_"+geoCoordinate.getEndLongitude();
                }
                return "null";
            }
        };
        return keyGenerator;
    }
}
