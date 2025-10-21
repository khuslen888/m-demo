package com.example.demo.service;

import com.example.demo.config.DemoConfig;
import com.example.demo.entity.base.MResponse;
import org.springframework.stereotype.Service;

@Service
public class DemoService {
    private final DemoConfig config;

    public DemoService(DemoConfig config) {
        this.config = config;
    }

    public MResponse<String> getInfo() {
        return MResponse.bb(String.format("%s v%s — %s", config.getName(), config.getVersion(), config.getMessage()));
    }

}
