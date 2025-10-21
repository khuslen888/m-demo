package com.example.demo.controller;

import com.example.demo.entity.TokenResponse;
import com.example.demo.entity.base.MResponse;
import com.example.demo.model.CalculatePointsRequest;
import com.example.demo.model.TokenRequest;
import com.example.demo.service.AuthService;
import com.example.demo.service.DemoService;
import com.example.demo.service.RewardPointService;
import com.example.demo.service.ThirdPartyService;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api")
public class DemoController {
    private final DemoService service;
    private final AuthService authService;
    private final RewardPointService rewardPointService;
    private final ThirdPartyService thirdPartyService;

    public DemoController(DemoService service, AuthService authService, RewardPointService rewardPointService, ThirdPartyService thirdPartyService) {
        this.service = service;
        this.authService = authService;
        this.rewardPointService = rewardPointService;
        this.thirdPartyService = thirdPartyService;
    }

    @GetMapping("/info")
    public MResponse<String> info() {
        return service.getInfo();
    }

    @PostMapping("/task/1")
    public MResponse<TokenResponse> getToken(@RequestBody TokenRequest request) {
        return authService.getToken(request);
    }

    @PostMapping("/task/2")
    // TODO task 2.3 write API documentaition for controller and response
    public MResponse<BigDecimal> calculatePoints(@RequestBody CalculatePointsRequest request) {
        return rewardPointService.calculatePoints(request.getAmount(), RewardPointService.CustomerType.valueOf(request.getType()), request.getDate());
    }

    // TODO task 3 MNT to currency convert rest
    public String convertCurrency() {
        return ""; // TODO call third party service
    }
}
