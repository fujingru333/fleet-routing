package com.incar.fleet.service;

import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.util.JSONPObject;
import com.incar.base.support_okhttp.OkHttpConfig;
import com.incar.base.util.JsonUtil;
import com.incar.fleet.enums.GDApiPropertiesEnum;
import io.swagger.v3.core.util.Json;
import okhttp3.*;
import okio.Buffer;
import okio.BufferedSource;
import org.apache.commons.logging.LogFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.configurationprocessor.json.JSONObject;

import javax.sound.midi.Soundbank;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import static com.incar.fleet.enums.GDApiPropertiesEnum.*;

public record PointRes(double distance, int timeInSeconds) {

    static Logger logger = LoggerFactory.getLogger(OkHttpConfig.class);
    private static final String KEY = "53f43d7cbfaa79a462cffae7e64dac81";

    private static final String ROUTE_URL = "https://restapi.amap.com/v5/direction/driving";

    public static PointRes get(double lng1, double lat1, double lng2, double lat2) throws IOException {
        //todo 调用高德api获取到对应的最短路程河时间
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
                return new PointRes(distance,timeInSeconds);
            }

        }catch (IOException ex){
            logger.error("出现异常->{}",ex.getMessage());
        }

        return null;
    }

    public static void main(String[] args) throws IOException {
        PointRes pointRes = get(116.481028,39.989643, 116.465302,40.004717);
        System.out.println(pointRes.toString());

    }
}

