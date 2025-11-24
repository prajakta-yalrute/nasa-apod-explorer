package com.apod.explorer.service;

import com.apod.explorer.model.Apod;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ApodService {

    @Value("${nasa.api.key:N8laRRMVKkcKgjXZ0TSZKDUwo7qFtg8E7lafkXUY}")
    private String apiKey;

    @Value("${nasa.api.url:https://api.nasa.gov/planetary/apod}")
    private String apiUrl;

    private final RestTemplate rest = new RestTemplate();

    @Cacheable(value = "apod", key = "'today'")
    public Apod getToday() {
        return rest.getForObject(apiUrl + "?api_key=" + apiKey, Apod.class);
    }

    @Cacheable(value = "apod", key = "'date:' + #date")
    public Apod getByDate(String date) {
        return rest.getForObject(apiUrl + "?date=" + date + "&api_key=" + apiKey, Apod.class);
    }

    @Cacheable(value = "apod", key = "'range:' + #start + ':' + #end")
    public Apod[] getRange(String start, String end) {
        ResponseEntity<Apod[]> resp = rest.getForEntity(apiUrl + "?start_date=" + start + "&end_date=" + end + "&api_key=" + apiKey, Apod[].class);
        return resp.getBody();
    }
}
