package com.mapfungautsi.javacrud;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

@Service
public class ExternalProductService {

    private final RestClient restClient;

    public ExternalProductService(
            @Value("${partner.api.url:https://cross-app-marketplace-a.onrender.com/api/products}")
            String partnerApiUrl) {

        this.restClient = RestClient.builder()
                .baseUrl(partnerApiUrl)
                .build();
    }

    // Retrieve products from Marketplace A
    public List<ExternalProduct> getExternalProducts() {

        try {

            ExternalProduct[] products = restClient.get()
                    .retrieve()
                    .body(ExternalProduct[].class);

            if (products == null) {
                return List.of();
            }

            return Arrays.asList(products);

        } catch (RestClientException exception) {

            System.err.println(
                    "Marketplace A temporarily unavailable: "
                            + exception.getMessage()
            );

            return List.of();
        }
    }

    // Product format received from Marketplace A
    public static class ExternalProduct {

        private Long id;
        private String name;
        private String description;
        private BigDecimal price;

        public ExternalProduct() {
        }

        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }
    }
}