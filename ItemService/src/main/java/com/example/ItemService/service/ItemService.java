package com.example.ItemService.service;

import com.example.ItemService.dto.ItemDTO;
import com.example.ItemService.entity.Item;
import com.example.ItemService.repository.ItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ItemService {

    @Autowired
    private ItemRepository itemRepository;

    public ItemDTO createItem(ItemDTO itemDTO) {
        Item item = new Item();
        item.setName(itemDTO.getName());
        item.setQuantity(itemDTO.getQuantity());
        item.setPrice(itemDTO.getPrice());
        item.setDescription(itemDTO.getDescription());

        Item savedItem = itemRepository.save(item);
        System.out.println("✅ Item created: " + savedItem.getName() + " (ID: " + savedItem.getId() + ")");

        return convertToDTO(savedItem);
    }

    public ItemDTO getItemById(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));
        return convertToDTO(item);
    }

    public List<ItemDTO> getAllItems() {
        return itemRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public ItemDTO updateItem(Long id, ItemDTO itemDTO) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));

        item.setName(itemDTO.getName());
        item.setQuantity(itemDTO.getQuantity());
        item.setPrice(itemDTO.getPrice());
        item.setDescription(itemDTO.getDescription());

        Item updatedItem = itemRepository.save(item);
        System.out.println(" Item updated: " + updatedItem.getName() + " (ID: " + updatedItem.getId() + ")");

        return convertToDTO(updatedItem);
    }

    public void deleteItem(Long id) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));
        itemRepository.deleteById(id);
        System.out.println(" Item deleted: ID " + id);
    }

    public ItemDTO updateItemQuantity(Long id, Integer quantityChange) {
        Item item = itemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Item not found with id: " + id));

        int oldQuantity = item.getQuantity();
        item.setQuantity(item.getQuantity() + quantityChange);
        Item updatedItem = itemRepository.save(item);
        System.out.println(" Item quantity updated: " + updatedItem.getName() + " (" + oldQuantity + " → " + updatedItem.getQuantity() + ")");

        return convertToDTO(updatedItem);
    }

    private ItemDTO convertToDTO(Item item) {
        ItemDTO dto = new ItemDTO();
        dto.setId(item.getId());
        dto.setName(item.getName());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());
        dto.setDescription(item.getDescription());
        return dto;
    }
}
