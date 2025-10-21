package com.example.demo.service;

import com.example.demo.config.DemoConfig;
import org.springframework.stereotype.Service;

@Service
public class ThirdPartyService {
    private final DemoConfig config;

    public ThirdPartyService(DemoConfig config) {
        this.config = config;
    }

    // TODO task 3 MNT to currency convert method

}
