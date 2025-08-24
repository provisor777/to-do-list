package com.malyavkodaniil.todoapp.repositories;

import com.malyavkodaniil.todoapp.model.ToDoItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


public interface ToDoItemRepository extends JpaRepository<ToDoItem,Long> {
}
