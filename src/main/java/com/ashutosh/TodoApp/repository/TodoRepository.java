package com.ashutosh.TodoApp.repository;

import com.ashutosh.TodoApp.entity.TodoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoRepository extends JpaRepository<TodoEntity,Long> {
}
