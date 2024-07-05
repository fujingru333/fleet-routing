package com.incar.fleet.enums;

public enum GDApiPropertiesEnum {

    GD_API_KEY("key"),
    GD_API_SIGNATURE("signature"),
    GD_API_VERSION("version"),
    GD_API_ORIGIN("origin"),
    GD_API_DESTINATION("destination"),
    GD_API_EXTENSIONS("extensions"),
    GD_API_OUTPUT("output"),
    GD_API_STRATEGY("strategy"),
    GD_API_SHOW_FIELDS("show_fields"),
    GD_API_CARTYPE("cartype"),
    GD_API_FERRY("ferry"),
    ;

    private String parameter;

    GDApiPropertiesEnum(String parameter){
        this.parameter=parameter;
    }

    public String getParameter() {
        return parameter;
    }



}
