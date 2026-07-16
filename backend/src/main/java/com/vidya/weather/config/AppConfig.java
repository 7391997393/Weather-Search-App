package com.vidya.weather.config;
import java.net.http.HttpClient;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.*;
import org.springframework.web.servlet.config.annotation.*;
@Configuration @EnableConfigurationProperties(WeatherProperties.class) public class AppConfig {
@Bean HttpClient httpClient(WeatherProperties p){ return HttpClient.newBuilder().connectTimeout(p.connectTimeout()).build(); }
@Bean WebMvcConfigurer cors(){ return new WebMvcConfigurer(){ public void addCorsMappings(CorsRegistry r){ r.addMapping("/api/**").allowedOrigins("http://localhost:5173","http://localhost:3000").allowedMethods("GET"); }}; }
}
