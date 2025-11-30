package com.hhw.week1.baker;

import com.hhw.week1.frosting.Frosting;
import com.hhw.week1.syrup.Syrup;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    private final Frosting frosting;
    private final Syrup syrup;

    public CakeBaker(Syrup syrup, Frosting frosting) {
        this.syrup = syrup;
        this.frosting = frosting;
    }


    public void bakeCake() {
        System.out.println("Start of cake baking process");
        System.out.println("Frosting Type :: "+frosting.getFrostingType());
        System.out.println("Syrup Type :: "+syrup.getSyrupType());
        System.out.println("Cake baking completed");
    }
}
