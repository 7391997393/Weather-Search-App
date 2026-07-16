package com.vidya.weather.dto;
public record WeatherResponse(String city,String country,double temperature,double feelsLike,String condition,String description,int humidity,double windSpeed,int pressure,double visibility,String sunrise,String sunset,String iconUrl,long observedAt) {}
