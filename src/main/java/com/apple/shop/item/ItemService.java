package com.apple.shop.item;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ItemService {

    private final ItemRepository itemRepository;

    public void saveItem(String title, Integer price) throws RuntimeException {
        if(title.length() >= 100 || price > Integer.MAX_VALUE || price < 0) {
            throw new RuntimeException();
        }
        Item item = new Item();
        item.setTitle(title);
        item.setPrice(price);
        itemRepository.save(item);
    }

    public List<Item> getAllItems() {
        return itemRepository.findAll();
    }

    public Item findItemById(Long id) {
        Optional<Item> result = itemRepository.findById(id);
        if(result.isPresent()) return result.get();
        else return null;
    }

    public void editItem(String title, Integer price, Long id) {
        if(price < 0 || title.length() >= 100) {
            throw new RuntimeException();
        }
        Item item = new Item();
        item.setId(id);
        item.setTitle(title);
        item.setPrice(price);
        itemRepository.save(item);
    }


}
