package com.eastmoney.cdtgo.tr.client.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * StatusController
 *
 * @author 王松涛
 * @since 2025/8/6
 **/
@RestController
@RequestMapping("/status")
@Validated
@RequiredArgsConstructor
public class StatusController {

    @GetMapping("/test")
    public String test() {
        return "hello";
    }

}
