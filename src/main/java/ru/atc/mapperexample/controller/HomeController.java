package ru.atc.mapperexample.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.atc.mapperexample.data.HomeFactory;
import ru.atc.mapperexample.data.MyFriendHome;
import ru.atc.mapperexample.data.MyHome;

@RestController
@RequestMapping("/home")
@RequiredArgsConstructor
public class HomeController {

    private final HomeFactory homeFactory;

    @GetMapping
    public MyFriendHome getMyFriendHome() {

        MyHome home = new MyHome(
                new MyHome.Bathroom("shower"),
                new MyHome.Bedroom("bed"),
                new MyHome.Kitchen("kitchen")
        );

        return homeFactory.createMyFriendHome(home,"nightstand","sink");
    }

}
