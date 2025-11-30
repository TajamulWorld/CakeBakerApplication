package com.hhw.week1.runner;

import com.hhw.week1.baker.CakeBaker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CakeBakerRunner implements CommandLineRunner {
    private final CakeBaker cakeBaker;

    public CakeBakerRunner(CakeBaker cakeBaker) {
        this.cakeBaker = cakeBaker;
    }

    @Override
    public void run(String... args) throws Exception {
        cakeBaker.bakeCake();
    }
}
