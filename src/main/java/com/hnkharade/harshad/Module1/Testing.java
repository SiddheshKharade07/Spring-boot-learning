package com.hnkharade.harshad.Module1;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class Testing {
    void test() {
        System.out.println("Testing...");
    }
}
