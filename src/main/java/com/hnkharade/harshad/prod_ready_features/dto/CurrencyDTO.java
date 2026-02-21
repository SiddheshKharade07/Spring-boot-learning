package com.hnkharade.harshad.prod_ready_features.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Map;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class CurrencyDTO {
    private Map<String, BigDecimal> data;
}