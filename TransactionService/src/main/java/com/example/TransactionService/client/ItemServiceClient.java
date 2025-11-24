package com.example.TransactionService.client;

import com.example.TransactionService.dto.ItemDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class ItemServiceClient {

    @Autowired
    private RestTemplate restTemplate;

    @Value("${ITEM_SERVICE_URL:http://localhost:8081}")
    private String itemServiceUrl;

    public ItemDTO getItemById(Long id) {
        String url = itemServiceUrl + "/api/items/" + id;
        return restTemplate.getForObject(url, ItemDTO.class);
    }

    public ItemDTO updateItemQuantity(Long id, Integer quantityChange) {
        String url = itemServiceUrl + "/api/items/" + id + "/quantity?quantityChange=" + quantityChange;
        return restTemplate.exchange(url,
                org.springframework.http.HttpMethod.PUT,
                null,
                ItemDTO.class).getBody();
    }
}

