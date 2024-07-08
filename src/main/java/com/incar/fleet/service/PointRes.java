package com.incar.fleet.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.incar.base.support_okhttp.OkHttpConfig;
import com.incar.base.util.JsonUtil;
import okhttp3.*;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheConfig;

import java.io.IOException;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

import static com.incar.fleet.enums.GDApiPropertiesEnum.*;

@CacheConfig(keyGenerator = "myKeyGenerator")
public record PointRes(double distance, int timeInSeconds) {

    static Logger logger = LoggerFactory.getLogger(OkHttpConfig.class);
    private static final String KEY = "53f43d7cbfaa79a462cffae7e64dac81";

    private static final String ROUTE_URL = "https://restapi.amap.com/v5/direction/driving";

    private static final Map<String,PointRes> CACHE = new ConcurrentHashMap<>();

    private static final StringBuffer CACHE_KEY = new StringBuffer();
    public static PointRes get(double lng1, double lat1, double lng2, double lat2) throws IOException {
        //todo 调用高德api获取到对应的最短路程河时间 并使用concurrenthashmap进行缓存
        if(StringUtils.isNoneBlank(CACHE_KEY.toString())){
            CACHE_KEY.setLength(0);
        }
        CACHE_KEY.append(lng1).append("_").append(lat1).append("to").append(lng2).append("_").append(lat2);
        PointRes pointRes = CACHE.get(CACHE_KEY.toString());
        if (Objects.nonNull(pointRes)) {
            return pointRes;
        }

        //构建 httpurl
        HttpUrl pathUrl = HttpUrl.get(ROUTE_URL)
                .newBuilder()
                .addQueryParameter(GD_API_ORIGIN.getParameter(), String.format("%f,%f", lng1, lat1)) //起点
                .addQueryParameter(GD_API_DESTINATION.getParameter(), String.format("%f,%f", lng2, lat2)) //终点
                .addQueryParameter(GD_API_OUTPUT.getParameter(), "json") //返回json格式
                .addQueryParameter(GD_API_STRATEGY.getParameter(),"32") //默认策略
                .addQueryParameter(GD_API_SHOW_FIELDS.getParameter(),"cost")//返回cost字段
                .addQueryParameter(GD_API_CARTYPE.getParameter(),"1")
                .addQueryParameter(GD_API_FERRY.getParameter(),"1")
                .addQueryParameter(GD_API_KEY.getParameter(), KEY) //key
                .build();

        //构建get请求
        Request request = new Request.Builder()
                .header("Content-Type","application/json")
                .url(pathUrl)
                .get()
                .build();

        //发送请求
        Call call = OkHttpConfig.instance.newCall(request);

        //获取响应
        Response response = call.execute();

        try(ResponseBody responseBody = response.body()){
            //对json字符串进行处理
            JsonNode jsonNode = JsonUtil.OBJECT_MAPPER.readTree(responseBody.string());
            if(jsonNode.isMissingNode()){
                return null;
            }
            JsonNode route = jsonNode.get("route");
            if(route.isMissingNode()){
                return null;
            }
            JsonNode paths = route.get("paths");
            if(!paths.isMissingNode() && paths.isArray()){
                JsonNode path = paths.get(0);
                double distance = path.get("distance").asDouble();
                JsonNode cost = path.get("cost");

                if(cost.isMissingNode()){
                    return null;
                }
                int timeInSeconds = cost.get("duration").asInt();
                PointRes cacheData = new PointRes(distance,timeInSeconds);
                CACHE.put(CACHE_KEY.toString(),cacheData);
                return cacheData;
            }

        }catch (IOException ex){
            logger.error("出现异常->{}",ex.getMessage());
        }

        return null;
    }
}

