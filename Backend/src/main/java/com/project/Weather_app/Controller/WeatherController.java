package com.cfs.Weather_app.Controller;

import com.cfs.Weather_app.DTO.Root;
import com.cfs.Weather_app.DTO.WeatherResponse;
import com.cfs.Weather_app.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@CrossOrigin
public class WeatherController {

    @Autowired
    private WeatherService weatherService;

    @GetMapping("/{city}")
    public String getResponse(@PathVariable String city){
        return weatherService.test();
    }

//    @GetMapping("/my/{city}")
//    public WeatherResponse getMyResponse(@PathVariable String city){
//        return weatherService.getData(city);
//    }

    @GetMapping("/forecast")
    public WeatherResponse getMyResponse(@RequestParam String city,@RequestParam int days){
        return weatherService.getData(city,days);

    }
}
