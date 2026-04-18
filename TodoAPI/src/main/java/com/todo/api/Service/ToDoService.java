package com.todo.api.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.todo.api.Entity.ToDo;
import com.todo.api.Enum.Status;
import com.todo.api.Exception.InvalidStatusException;
import com.todo.api.Exception.TodoNotFoundException;
import com.todo.api.Repository.ToDoRepository;

import com.todo.api.DTO.*;



@Service
public class ToDoService {

    @Autowired
    private ToDoRepository toDoRepository;

    public ToDo createToDo(ToDo toDo) {
        toDo.setStatus(Status.PENDING);
        return toDoRepository.save(toDo);
    }

    public List<ToDo> getAllToDos() {
    	List<ToDo> list = toDoRepository.findAll();
    	if(list.isEmpty()) {		
    		throw new TodoNotFoundException("No Todo List found");
    	}
        return list;
    }

    public void deleteToDo(Long id) {
        ToDo todo = toDoRepository.findById(id)
                .orElseThrow(() -> new TodoNotFoundException("Todo List not found with id: " + id));
        toDoRepository.deleteById(id);

    }

    public void updateToDo(UpdateTodoRequest toDo, Long status) {

        ToDo existing = toDoRepository.findById(toDo.getId())
                .orElseThrow(() -> new TodoNotFoundException("Todo List not found with id: " + toDo.getId()));

        existing.setStatus(Status.fromCode(status.intValue()));
        existing.setTitle(toDo.getTitle());
        existing.setDescription(toDo.getDescription());
        toDoRepository.save(existing);

    }

    public ToDo getTodoBasedID(Long todoId) {
        ToDo existing = toDoRepository.findById(todoId)
                .orElseThrow(() -> new TodoNotFoundException("Todo List not found with id: " + todoId));

        return existing;

    }

    public List<ToDo> getTodoBasedStatus(Long status) {
        List<ToDo> list = new ArrayList<ToDo>();
        String statString = "";
        if (status == 1) {
            list = toDoRepository.findByStatus(Status.PENDING);
            statString = Status.PENDING.toString();
        } else if (status == 2) {
            list = toDoRepository.findByStatus(Status.COMPLETED);
            statString = Status.COMPLETED.toString();
        } else if (status == 3) {
            list = toDoRepository.findByStatus(Status.IN_PROGRESS);
            statString = Status.IN_PROGRESS.toString();
        } else {
            throw new InvalidStatusException("Invalid Status, Status Code : " + status + ", Not found");
        }

        

        if (list.isEmpty()) {
            throw new TodoNotFoundException("No Data Found for Todo Status : " + statString);
        }
        return list;

    }

}
