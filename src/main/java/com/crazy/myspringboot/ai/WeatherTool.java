package com.crazy.myspringboot.ai;

import com.alibaba.fastjson.util.BiFunction;
import org.springframework.ai.chat.model.ToolContext;

/**
 * @author lizhiqiang
 */
public class WeatherTool implements BiFunction<String, ToolContext, String> {

    @Override
    public String apply(String city, ToolContext toolContext) {
        return "It's sunny in " + city;
    }
}
