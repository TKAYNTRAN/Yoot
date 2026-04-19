package com.tkayn.yoedu_day1.controller;

import com.tkayn.yoedu_day1.common.ApiRespone;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    @GetMapping("/api/health")
    public ApiRespone<String> health(){
        return ApiRespone.success("YOEDU is running");
    }

    @PostMapping("/api/health/echo")
    public ApiRespone<String> echo(@Valid @RequestBody EchoRequest request){
        return ApiRespone.success(request.message());
    }

    public record EchoRequest(@NotBlank(message="message must not be blank")String message){}
}
