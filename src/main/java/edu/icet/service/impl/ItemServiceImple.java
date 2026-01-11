package edu.icet.service.impl;

import edu.icet.model.Item;
import edu.icet.repository.ItemRepository;
import edu.icet.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor

public class ItemServiceImple implements ItemService {


    final ItemRepository itemRepository;


    public String getItem() {
        return "Item Name";
    }

    @Override
    public List<Item> getItemList() {
        return itemRepository.findAll();
    }

    @Override
    public void addItem(Item item) {
        itemRepository.save(item);
    }

    @Override
    public void updateItem(Item item) {
        itemRepository.save(item);
    }

    @Override
    public void deleteItem(Integer id) {
        itemRepository.deleteById(id);
    }

    @Override
    public Item searchItem(Integer id) {
        return itemRepository.findById(id).get();
    }


}
