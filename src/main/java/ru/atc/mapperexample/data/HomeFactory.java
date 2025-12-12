package ru.atc.mapperexample.data;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import ru.atc.mapperexample.mapper.HomeMapper;

@Component
@RequiredArgsConstructor
public class HomeFactory {

    private final HomeMapper homeMapper;

    public MyFriendHome createMyFriendHome(MyHome myHome, String nightstand, String sink) {
        return homeMapper.toMyFriendHome(myHome, nightstand, sink);
    }

}
