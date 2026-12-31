package com.kunning.springboot.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

@Slf4j
@Controller
@ResponseBody
public class StudentController {

    @RequestMapping(value = "/student/query", method = RequestMethod.GET)
    public Object hello111() {
        log.info("【hello】【开始执行】");

        return "Hello World!";
    }

    @RequestMapping(value = "/student/update", method = RequestMethod.POST)
    public Object hello222() {
        log.info("【hello】【开始执行】");

        return "Hello World!";
    }

}
