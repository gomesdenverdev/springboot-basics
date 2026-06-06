package com.digital_artyfact.schoolcore_admin_api;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Car {

    @Autowired
    private Dog dog;

    @GetMapping("/drive")
    public String Drive() {
        return "Vroom Vroom";
    }

    @GetMapping("/passenger-noise")
    public String MakePassengerNoise() {
        return dog.Bark();
    }

}
