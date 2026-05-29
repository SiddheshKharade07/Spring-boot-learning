package com.hnkharade.harshad.springAi.tool;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RouterTools {

    @Tool(
            name = "reboot_router",
            description = "reboot the router with the serial number (e.g. serial number: a123)"
    )
    public String rebootRouter(
            @ToolParam(description = "The serial no. of router which needs to be reboot", required = true)
            String serialNo) {
        return "Router with serial number " + serialNo + " has been restarted successfully.";
    }
}
