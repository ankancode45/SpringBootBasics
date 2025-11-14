package com.example.controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class DemoController {

    @RequestMapping(method = RequestMethod.GET,value="Ankan")
    public String hello()
        {
        return "Hello...How are you?";
        }


    @GetMapping("Asmit")
    public String hello2()
    {
        return "<body bgcolor='red' text='yellow'><h1>Hello...How are you?</h1></body>";
    }

    @GetMapping("abc/{name}")
    public String takeName(@PathVariable String name)
    {
        return "Hello"+name.toUpperCase();
    }

    @GetMapping("sum/{a}/{b}")
    public String addNum(@PathVariable int a,@PathVariable int b)
    {
        return "The Sum is"+(a+b);
    }

}
