package com.todo.api.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.todo.api.Entity.ToDo;
import com.todo.api.Enum.Status;

@Repository
public interface ToDoRepository extends JpaRepository<ToDo, Long> {
	
	List<ToDo> findByStatus(Status status);

}
