package com.cfs.Weather_app.Service;

import com.cfs.Weather_app.DTO.DateAndTemp;
import com.cfs.Weather_app.DTO.Forecastday;
import com.cfs.Weather_app.DTO.Root;
import com.cfs.Weather_app.DTO.WeatherResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;

@Service
public class WeatherService {

    @Value("${weather.api.url}")
    private String apiurl;

    @Value("${weather.api.key}")
    private String apikey;

    @Value("${weather.api.forecastUrl}")
    private String apiforecasturl;

    private RestTemplate template = new RestTemplate();   //creates an object
    public String test(){
        return "Good";
    }

    public WeatherResponse getData(String city,int days){
        String url = apiforecasturl+"?key="+apikey+"&q="+city+"&days="+days;
        Root response = template.getForObject(url, Root.class);  // used to send a request over the internet to get the information from the weather api wewbsite's server
        WeatherResponse weatherResponse = new WeatherResponse();
        weatherResponse.setName(response.getLocation().name);
        weatherResponse.setRegion(response.getLocation().region);
        weatherResponse.setCountry(response.getLocation().country);
        weatherResponse.setCondition(response.getCurrent().getCondition().text);
        ArrayList<Forecastday> list = new ArrayList<>();
        list = response.getForecast().getForecastday();
        if(days<3){
            for(int i = 0; i < days; i++){
                DateAndTemp dateAndTemp = new DateAndTemp();
                dateAndTemp.setDate(list.get(i).getDate());
                dateAndTemp.setMax_temp(list.get(i).day.maxtemp_c);
                dateAndTemp.setMin_temp(list.get(i).day.mintemp_c);
                weatherResponse.getList().add(dateAndTemp);
            }
        }
        else{
            for(int i = 0; i < 3; i++){
                DateAndTemp dateAndTemp = new DateAndTemp();
                dateAndTemp.setDate(list.get(i).getDate());
                dateAndTemp.setMax_temp(list.get(i).day.maxtemp_c);
                dateAndTemp.setMin_temp(list.get(i).day.mintemp_c);
                weatherResponse.getList().add(dateAndTemp);
            }
        }

        return weatherResponse;
    }

}
