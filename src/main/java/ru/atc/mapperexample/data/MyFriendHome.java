package ru.atc.mapperexample.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MyFriendHome {

    private Bathroom bathroomInfo;
    private Bedroom bedroomInfo;
    private Kitchen kitchenInfo;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Bathroom {
        private String shower;
        private String nightstand;
        private String sink;
    }
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Bedroom {
        private String bed;
    }
    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Kitchen {
        private String diningTable;
    }

}
