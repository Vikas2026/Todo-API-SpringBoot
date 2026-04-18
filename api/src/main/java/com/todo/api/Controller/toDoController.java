package com.todo.api.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.todo.api.Entity.ToDo;
import com.todo.api.Service.ToDoService;

import com.todo.api.DTO.*;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(
        name = "Todo Management",
        description = "APIs for creating, updating, retrieving, and deleting todos"
)
public class toDoController {

    @Autowired
    private ToDoService toDoService;

    @GetMapping("/GetAllToDos")
    public ResponseEntity<List<ToDo>> getAllToDos() {
        List<ToDo> list = toDoService.getAllToDos();
        return new ResponseEntity<>(list, HttpStatus.OK);
    }

    @PostMapping("/CreateTodo")
    public ToDo createToDo(@RequestBody ToDo todo) {
        return toDoService.createToDo(todo);
    }

    @DeleteMapping("DeleteTodos")
    public ResponseEntity<?> deleteToDos(@RequestParam Long TodoId) {
        toDoService.deleteToDo(TodoId);

        return new ResponseEntity<>("Successfully Deleted Todo List with Id : " + TodoId, HttpStatus.OK);
    }

    @PutMapping("/UpdateTodos")
    public ResponseEntity<?> updateTodos(@RequestBody UpdateTodoRequest todo, @Parameter(description = "1.Pending  2.Completed  3.In Progress", required = true) @RequestParam Long Status) {
        toDoService.updateToDo(todo, Status);

        return new ResponseEntity<>("Successfully Updated Todo List with Id : " + todo.getId(), HttpStatus.OK);
    }

    @GetMapping("GetTodoBasedonID")
    public ResponseEntity<ToDo> getTodoID(@RequestParam Long TodoId) {
        ToDo toDo = toDoService.getTodoBasedID(TodoId);

        return new ResponseEntity<>(toDo, HttpStatus.OK);
    }

    @GetMapping("/GetTodoBasedonStatus")
    public ResponseEntity<List<ToDo>> getTodoStatus(@Parameter(description = "1.Pending  2.Completed  3.In Progress", required = true) @RequestParam Long status) {

        List<ToDo> list = toDoService.getTodoBasedStatus(status);

        return new ResponseEntity<>(list, HttpStatus.OK);
    }


}
