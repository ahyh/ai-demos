package com.yanhuan.ai.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.util.function.Function;

/**
 * Function calling
 */
@Configuration
public class CalService {

    public record AddOperation(int a, int b) {

    }

    public record MulOperation(int a, int b) {

    }

    @Bean
    @Description("加法运算")
    public Function<AddOperation, Integer> addOperation() {
        return req -> {
            return req.a + req.b;
        };
    }

    @Bean
    @Description("乘法运算")
    public Function<AddOperation, Integer> mulOperation() {
        return req -> {
            return req.a * req.b;
        };
    }
}
