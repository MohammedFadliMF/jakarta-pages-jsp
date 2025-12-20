package com.domain;

import java.sql.Timestamp;

public record Country(int country_id,String country, Timestamp lastUpdate) {
	public Country(int countryId, String country) {
        this(countryId, country, null);
    }
	
}
