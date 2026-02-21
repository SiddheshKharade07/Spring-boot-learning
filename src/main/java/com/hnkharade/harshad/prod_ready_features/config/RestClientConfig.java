package com.hnkharade.harshad.prod_ready_features.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.RestClient;

import static org.springframework.http.HttpHeaders.CONTENT_TYPE;
import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

@Configuration
public class RestClientConfig {

    Logger log = LoggerFactory.getLogger(RestClientConfig.class);

    @Value("${employeeService.base.url}")
    private String EMPLOYEE_BASE_URL;

    @Value("${currency.api.base.url}")
    private String CURRENCY_BASE_URL;


    @Bean
    @Qualifier("employeeRestClient")
    RestClient getRestClientEmployeeService() {

        return RestClient.builder()
                .baseUrl(EMPLOYEE_BASE_URL)
                .defaultHeader(CONTENT_TYPE, APPLICATION_JSON_VALUE)
                .defaultStatusHandler(HttpStatusCode::is5xxServerError, (req, res) -> {
                    log.error(new String(res.getBody().readAllBytes()));
                    throw new RuntimeException("server error occurred");
                })
                .build();
    }

    @Bean
    @Qualifier("currencyRestClient")
    RestClient getCurrencyConverterService(
            @Value("${currency.api.key}") String apiKey) {

        return RestClient.builder()
                .baseUrl(CURRENCY_BASE_URL)
                .defaultHeader(CONTENT_TYPE, APPLICATION_JSON_VALUE)
                .defaultStatusHandler(HttpStatusCode::is5xxServerError, (req, res) -> {
                    log.error(new String(res.getBody().readAllBytes()));
                    throw new RuntimeException("server error occurred");
                })
                .build();
    }
}
