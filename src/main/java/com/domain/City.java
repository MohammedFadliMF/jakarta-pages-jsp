package com.domain;

import java.sql.Timestamp;

public record City(int city_id,String city,int country_id, Timestamp lastUpdate) {
	public City(int cityId, String city, int countryId) {
        this(cityId, city, countryId, null);
    }
}
