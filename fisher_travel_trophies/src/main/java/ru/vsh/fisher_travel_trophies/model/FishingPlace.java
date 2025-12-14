package ru.vsh.fisher_travel_trophies.model;

public class FishingPlace {
    Double location_lat;
    Double location_lon;

    FishingPlace getLocation()
    {
        return this;
    }

    void findLocationByAddress(String address)
    {
        //TODO: получение координат по текстовому адресу

    }

}
