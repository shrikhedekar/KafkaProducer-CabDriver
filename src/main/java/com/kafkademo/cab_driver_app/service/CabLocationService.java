package com.kafkademo.cab_driver_app.service;

import com.kafkademo.cab_driver_app.config.AppContants;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class CabLocationService {

    @Autowired
    private KafkaTemplate<String,Object> kafkaTemplate;

    public boolean updateLocation(String location) {
        kafkaTemplate.send(AppContants.CAB_LOCATION,location);
        return true;
    }
}
