package com.vidya.weather.service;
import java.net.URI;
 import java.net.URLEncoder;
 import java.net.http.HttpClient;
 import java.net.http.HttpRequest;
 import java.net.http.HttpResponse;
 import java.net.http.HttpTimeoutException;
 import java.nio.charset.StandardCharsets;
 import java.time.Duration;
 import java.time.Instant;
 import java.time.ZoneOffset;
 import java.time.format.DateTimeFormatter;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.vidya.weather.config.WeatherProperties;
import com.vidya.weather.dto.WeatherResponse;
import com.vidya.weather.exception.WeatherException;
@Service public class WeatherService { private final HttpClient client; private final WeatherProperties props; private final ObjectMapper mapper; public WeatherService(HttpClient c,WeatherProperties p,ObjectMapper m){client=c;props=p;mapper=m;} public WeatherResponse getWeather(String city){ if(props.apiKey()==null||props.apiKey().isBlank()) throw new WeatherException(HttpStatus.SERVICE_UNAVAILABLE,"CONFIGURATION_ERROR","Weather API key is not configured."); try {String q=URLEncoder.encode(city,StandardCharsets.UTF_8); URI uri=URI.create(props.baseUrl()+"/data/2.5/weather?q="+q+"&appid="+props.apiKey()+"&units=metric"); HttpRequest req = HttpRequest.newBuilder(uri)
        .timeout(Duration.ofSeconds(30))
        .GET()
        .build(); HttpResponse<String> res=client.send(req,HttpResponse.BodyHandlers.ofString()); if(res.statusCode()==404) throw new WeatherException(HttpStatus.NOT_FOUND,"CITY_NOT_FOUND","No weather found for that city."); if(res.statusCode()==429) throw new WeatherException(HttpStatus.SERVICE_UNAVAILABLE,"RATE_LIMITED","Weather service rate limit reached. Try again shortly."); if(res.statusCode()>=400) throw new WeatherException(HttpStatus.SERVICE_UNAVAILABLE,"UPSTREAM_ERROR","Weather provider is currently unavailable."); JsonNode n=mapper.readTree(res.body()); int offset=n.path("timezone").asInt(); DateTimeFormatter tf=DateTimeFormatter.ofPattern("h:mm a"); return new WeatherResponse(n.path("name").asText(),n.path("sys").path("country").asText(),n.path("main").path("temp").asDouble(),n.path("main").path("feels_like").asDouble(),n.path("weather").path(0).path("main").asText(),n.path("weather").path(0).path("description").asText(),n.path("main").path("humidity").asInt(),n.path("wind").path("speed").asDouble(),n.path("main").path("pressure").asInt(),n.path("visibility").asDouble()/1000,format(n.path("sys").path("sunrise").asLong(),offset,tf),format(n.path("sys").path("sunset").asLong(),offset,tf),"https://openweathermap.org/img/wn/"+n.path("weather").path(0).path("icon").asText()+"@2x.png",n.path("dt").asLong()); } catch(HttpTimeoutException e){throw new WeatherException(HttpStatus.GATEWAY_TIMEOUT,"TIMEOUT","Weather request timed out.");} catch(WeatherException e){throw e;} catch(Exception e){Thread.currentThread().interrupt(); throw new WeatherException(HttpStatus.SERVICE_UNAVAILABLE,"UPSTREAM_ERROR","Unable to contact the weather provider.");} } private String format(long epoch,int offset,DateTimeFormatter f){return Instant.ofEpochSecond(epoch).atOffset(ZoneOffset.ofTotalSeconds(offset)).format(f);} }
