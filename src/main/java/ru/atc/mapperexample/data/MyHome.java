package ru.atc.mapperexample.data;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class MyHome {

    private Bathroom bathroomInfo;
    private Bedroom bedroomInfo;
    private Kitchen kitchenInfo;

    @Getter
    @Setter
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Bathroom {
        private String shower;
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
