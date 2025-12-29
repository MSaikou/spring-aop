package com.bahkade.service;

import com.bahkade.aspects.Log;
import com.bahkade.aspects.SecuredByAspect;
import org.springframework.stereotype.Service;

@Service
public class IMetierImplementation implements IMetier {
    @Override
    @Log
    @SecuredByAspect(roles = {"ADMIN","USER"})
    public void process() {
        System.out.println("Processing Metier Implementation");
    }

    @Override
    @SecuredByAspect(roles = {"ADMIN"})
    public double compute() {
        return 35.5;
    }
}
