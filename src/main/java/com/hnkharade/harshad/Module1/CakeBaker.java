package com.hnkharade.harshad.Module1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {
    private final Syrup s;
    private final Frosting f;

//    Constructor DI Injection
    public CakeBaker(Syrup s, Frosting f) {
        this.s = s;
        this.f = f;
    }

    void bakeCake() {
        System.out.println("Syrup: " + s.getSyrupType());
        System.out.println("Frosting: " + f.getFrostingType());
    }
}
