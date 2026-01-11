package edu.icet.service;
import edu.icet.model.Item;

import java.util.List;

public interface ItemService {
     String getItem();
    public List<Item> getItemList();
    public void addItem(Item item);
    void  updateItem(Item item);
    void deleteItem(Integer id);
    Item searchItem(Integer id);
}
