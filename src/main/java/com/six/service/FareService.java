package com.six.service;

import com.six.utils.LatLon;
import org.springframework.stereotype.Service;

@Service
public class FareService {
    private static final double PRICE_PER_KM = 15.0;

    public double calculatePrice(LatLon from, LatLon to) {
        return from.distanceTo(to) * PRICE_PER_KM;
    }
}
