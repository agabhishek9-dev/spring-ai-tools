package com.letslearn.springai.tools;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.context.i18n.LocaleContextHolder;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SimpleDateTimeTool {

    Logger logger = LoggerFactory.getLogger(SimpleDateTimeTool.class);

    @Tool(description = "Get the local date and time in user's zone")
    public String getCurrentDataTime(){
        logger.info("Tool calling ---");
        logger.info("Get the user's local date and time in his/her zone ---");
        return LocalDateTime
                .now()
                .atZone(LocaleContextHolder.getTimeZone().toZoneId())
                .toString();
    }

    @Tool(description = "Set the alarm for given time.")
    public void setAlarm(@ToolParam(description = "Time in ISO-8601 format") String time){
        LocalDateTime dateTime = LocalDateTime.parse(time, DateTimeFormatter.ISO_DATE_TIME);
        logger.info("Set the alarm for given time. {}", dateTime);
    }

}
