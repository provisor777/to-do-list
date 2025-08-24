package com.malyavkodaniil.todoapp.controllers;


import com.malyavkodaniil.todoapp.model.ToDoItem;
import com.malyavkodaniil.todoapp.repositories.ToDoItemRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ToDoController implements CommandLineRunner {

    private final ToDoItemRepository toDoItemRepository;

    public ToDoController(ToDoItemRepository toDoItemRepository) {
        this.toDoItemRepository = toDoItemRepository;
    }

    @GetMapping
   public String index(Model model){


        List<ToDoItem> allTodos = toDoItemRepository.findAll();
        model.addAttribute("allTodos", allTodos);
        model.addAttribute("newTodo", new ToDoItem());
        return "index";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute ToDoItem toDoItem){
        toDoItemRepository.save(toDoItem);

        return "redirect:/";
    }
@PostMapping("/delete/{id}")
public String deleteToDoItem(@PathVariable("id") Long id){

        toDoItemRepository.deleteById(id);

        return "redirect:/";

}

@PostMapping("/removeAll")
public String removeAllItems(){
        toDoItemRepository.deleteAll();

        return "redirect:/";
}

@PostMapping("/search")
public  String searchToDoItems(@RequestParam("searchTerm") String searchTerm, Model model){

    List<ToDoItem> allItems = toDoItemRepository.findAll();
    List<ToDoItem> searchResults = new ArrayList<>();


    for (ToDoItem item:allItems){
        if (item.getTitle().toLowerCase().contains(searchTerm.toLowerCase()))
            searchResults.add(item);

    }



    model.addAttribute("allTodos", searchResults);
    model.addAttribute("newTodo", new ToDoItem());
    model.addAttribute("searchTerm", searchTerm);
    return "index";
}



    @Override
    public void run(String... args) throws Exception {
        toDoItemRepository.save(new ToDoItem("Item 1"));
        toDoItemRepository.save(new ToDoItem("Item 2"));

    }
}
