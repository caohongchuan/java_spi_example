package com.chc;

import top.chc.api.MyService;

public class MyServiceImpl implements MyService {
    @Override
    public String doService(){
        return "service";
    }
}
