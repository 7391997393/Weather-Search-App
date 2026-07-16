package com.vidya.weather.dto;
import java.time.Instant;
public record ApiError(String code,String message,int status,Instant timestamp) {}
