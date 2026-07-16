package com.vidya.weather.exception;
import org.springframework.http.HttpStatus;
public class WeatherException extends RuntimeException { private final HttpStatus status; private final String code; public WeatherException(HttpStatus s,String c,String m){super(m);status=s;code=c;} public HttpStatus status(){return status;} public String code(){return code;} }
