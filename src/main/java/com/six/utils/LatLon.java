package com.six.utils;

public record LatLon(
        double lat,
        double lon
) {
    private static final double EARTH_RADIUS = 6378.0;

    public double distanceTo(LatLon other) {
        double diffLat = other.lat - lat;
        double diffLon = other.lon - lon;
        double havTheta = haversine(diffLat) + Math.cos(Math.toRadians(lat)) * Math.cos(Math.toRadians(other.lat)) * haversine(diffLon);
        return 2 * Math.asin(Math.sqrt(havTheta)) * EARTH_RADIUS;
    }

    private double haversine(double theta) {
        return (1.0 - Math.cos(Math.toRadians(theta))) / 2.0;
    }
}
