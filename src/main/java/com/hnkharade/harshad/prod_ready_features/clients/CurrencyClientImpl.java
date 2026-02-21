    package com.hnkharade.harshad.prod_ready_features.clients;

    import com.hnkharade.harshad.prod_ready_features.advice.ApiResponse;
    import com.hnkharade.harshad.prod_ready_features.dto.CurrencyDTO;
    import org.slf4j.Logger;
    import org.slf4j.LoggerFactory;
    import org.springframework.beans.factory.annotation.Qualifier;
    import org.springframework.beans.factory.annotation.Value;
    import org.springframework.core.ParameterizedTypeReference;
    import org.springframework.http.HttpStatusCode;
    import org.springframework.stereotype.Service;
    import org.springframework.web.client.RestClient;

    import java.util.List;
    import java.util.Map;

    @Service
    public class CurrencyClientImpl implements CurrencyClient {

        Logger log = LoggerFactory.getLogger(CurrencyClientImpl.class);

        private final String CURRENCY_API_KEY;

        private final RestClient restClient;

        public CurrencyClientImpl(@Qualifier("currencyRestClient") RestClient restClient, @Value("${currency.api.key}")String apikey) {
            this.restClient = restClient;
            this.CURRENCY_API_KEY = apikey;
        }

        @Override
        public CurrencyDTO getExchangeRate(String baseCurrency, List<String> currencies) {
            log.trace("trying to get currency exchange rate in getExchangeRate");

            try {
                log.info("Attempting to call currency converter rest client in getExchangeRate");
                CurrencyDTO currencyDTOResponse = restClient.get()
                        .uri(uriBuilder -> uriBuilder
                                .path("/latest")
                                .queryParam("apikey", CURRENCY_API_KEY)
                                .queryParam("base_currency", baseCurrency)
                                .queryParam("currencies", String.join(",", currencies))
                                .build())
                        .retrieve()
                        .onStatus(HttpStatusCode::is4xxClientError, (req, res) -> {
                            String errorBody = new String(res.getBody().readAllBytes());
                            log.error("Client error: {}", errorBody);
                            throw new RuntimeException("Currency API client error: " + errorBody);
                        })
                        .body(CurrencyDTO.class);

                log.debug("successfully retrieved currency exchange rates in getExchangeRate");
                log.trace("retrieved data: {}", currencyDTOResponse);
                return currencyDTOResponse;

            } catch (Exception exception) {
                log.error("Exception occurred in getExchangeRate", exception);
                throw new RuntimeException("Currency API call failed", exception);
            }
        }

        @Override
        public CurrencyDTO rawCall(String baseCurrency, List<String> currencies) {
            String rawResponse = restClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .path("/latest")
                            .queryParam("apikey", CURRENCY_API_KEY)
                            .queryParam("base_currency", baseCurrency)
                            .queryParam("currencies", String.join(",", currencies))
                            .build())
                    .retrieve()
                    .body(String.class);

            log.info("RAW RESPONSE: {}", rawResponse);
            return null;
        }
    }
