package msd.javaprogram.To_Do_List.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import msd.javaprogram.To_Do_List.Repositories.TaskRepo;
import msd.javaprogram.To_Do_List.dto.TaskDto;
import msd.javaprogram.To_Do_List.entity.Task;
import msd.javaprogram.To_Do_List.mapper.TaskMapper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class Taskservice {
    private final TaskRepo taskRepo;

    public TaskDto addTask(TaskDto dto){
        Task task = Task.builder()
                .description(dto.getDescription())
                .status(dto.getStatus())
                .createdAt(LocalDateTime.now())
                .build();

        Task saved = taskRepo.save(TaskMapper.toEntity(dto));
        return TaskMapper.toDto(saved);
    }

public List<TaskDto> getAllTasks(){
        return taskRepo.findAll().stream().map(TaskMapper::toDto).toList();
}

public TaskDto updateTask( Long id , TaskDto dto ){
Task task = taskRepo.findById(id)
        .orElseThrow(() ->new RuntimeException("Task not found"));
task.setDescription(dto.getDescription());
task.setStatus(dto.getStatus());
return TaskMapper.toDto(task);
}

public void deleteTask(Long id){
taskRepo.deleteById(id);
}

}
