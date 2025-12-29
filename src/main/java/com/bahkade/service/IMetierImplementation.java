package com.bahkade.service;

import com.bahkade.aspects.Log;
import org.springframework.stereotype.Service;

@Service
public class IMetierImplementation implements IMetier {
    @Override
    @Log
    public void process() {
        System.out.println("Processing Metier Implementation");
    }

    @Override
    @Log
    public double compute() {
        return 35.5;
    }
}
