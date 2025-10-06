package com.todo;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

  private final TodoRepository repo;

  public TodoController(TodoRepository repo) {
    this.repo = repo;
  }

  @GetMapping
  public List<Todo> all() {
    return repo.findAll();
  }

  @PostMapping
  public Todo create(@RequestBody Todo t) {
    return repo.save(t);
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> delete(@PathVariable Long id) {
    if (!repo.existsById(id)) return ResponseEntity.notFound().build();
    repo.deleteById(id);
    return ResponseEntity.noContent().build();
  }
}
