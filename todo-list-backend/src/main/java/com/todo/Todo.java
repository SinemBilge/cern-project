package com.todo;

import javax.persistence.*;

@Entity
@Table(name = "todo")
public class Todo {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String task;
  private Integer priority;

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }
  public String getTask() { return task; }
  public void setTask(String task) { this.task = task; }
  public Integer getPriority() { return priority; }
  public void setPriority(Integer priority) { this.priority = priority; }
}
