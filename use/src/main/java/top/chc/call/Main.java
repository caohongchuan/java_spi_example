package top.chc.call;

import java.util.ServiceLoader;

import top.chc.api.MyService;

public class Main {
    public static void main(String[] args) {
        ServiceLoader<MyService> loader = ServiceLoader.load(MyService.class);
        for(MyService myService : loader){
            System.out.println(myService.doService());
        }
    }
}