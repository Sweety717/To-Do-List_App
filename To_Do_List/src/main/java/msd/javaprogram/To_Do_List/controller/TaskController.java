package msd.javaprogram.To_Do_List.controller;

import lombok.RequiredArgsConstructor;
import msd.javaprogram.To_Do_List.dto.TaskDto;
import msd.javaprogram.To_Do_List.service.Taskservice;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/tasks")
public class TaskController {
    private final Taskservice taskservice;
@PostMapping
@ResponseStatus(HttpStatus.CREATED)
    public TaskDto addTask(@RequestBody TaskDto dto){
        return taskservice.addTask(dto);
    }

    @GetMapping
    public List<TaskDto>getTasks(){
    return taskservice.getAllTasks();
    }

    @PutMapping("/{id}")
    public TaskDto updateTask(@PathVariable Long id , @RequestBody TaskDto dto){
    return taskservice.updateTask(id , dto);

    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTask(@PathVariable Long id){
    taskservice.deleteTask(id);
    }

}
