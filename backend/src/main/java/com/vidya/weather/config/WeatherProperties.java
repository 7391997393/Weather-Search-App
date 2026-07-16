package com.vidya.weather.config;
import java.time.Duration;
import org.springframework.boot.context.properties.ConfigurationProperties;
@ConfigurationProperties(prefix="weather") public record WeatherProperties(String apiKey,String baseUrl,Duration connectTimeout,Duration readTimeout) {}
