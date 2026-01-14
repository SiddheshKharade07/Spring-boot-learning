package com.hnkharade.harshad.Module1.impl;

import com.hnkharade.harshad.Module1.Syrup;
import org.springframework.stereotype.Component;

@Component
public class StrawberrySyrup implements Syrup {
    @Override
    public String getSyrupType() {
        return "Strawberry syrup";
    }
}
