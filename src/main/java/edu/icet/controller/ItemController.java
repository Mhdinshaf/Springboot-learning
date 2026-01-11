package edu.icet.controller;

import edu.icet.model.Item;
import edu.icet.service.ItemService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/Item")
public class ItemController {

    final ItemService itemService;

    @GetMapping("/get-item")
    public List<Item> getAllItemobj(){
     return itemService.getItemList();
    }

    @PostMapping("/add-item")
    public void addItem(@RequestBody Item item){
        itemService.addItem(item);
    }

    @PostMapping("/update-item")
    public void updateItemobj(@RequestBody Item item){
        itemService.updateItem(item);
    }
    @DeleteMapping("/delete-item")
    public void deleteItemobj(@PathVariable Integer id){
        itemService.deleteItem(id);
    }
    @GetMapping("/search-item")
    public Item serachItecm(@PathVariable Integer id){
        return itemService.searchItem(id);
    }


}
