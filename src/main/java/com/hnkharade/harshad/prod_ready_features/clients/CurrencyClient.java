package com.hnkharade.harshad.prod_ready_features.clients;

import com.hnkharade.harshad.prod_ready_features.dto.CurrencyDTO;

import java.util.List;

public interface CurrencyClient {
    CurrencyDTO getExchangeRate(String baseCurrency, List<String> currencies);

    CurrencyDTO rawCall(String baseCurrency, List<String> currencies);
}
