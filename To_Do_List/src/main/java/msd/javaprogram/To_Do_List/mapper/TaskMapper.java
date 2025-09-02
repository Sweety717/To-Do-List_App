package msd.javaprogram.To_Do_List.mapper;

import msd.javaprogram.To_Do_List.dto.TaskDto;
import msd.javaprogram.To_Do_List.entity.Task;

public final class TaskMapper {
    private TaskMapper(){}
    public static Task toEntity(TaskDto dto){
        if(dto == null) return null;
        return Task.builder()
                .id(dto.getId())
                .description(dto.getDescription())
                .status(dto.getStatus())
                .createdAt(dto.getCreatedAt())
                .build();
    }
    public static TaskDto toDto(Task entity){
        if(entity == null) return null;
        return TaskDto.builder()
                .id(entity.getId())
                .description(entity.getDescription())
                .status(entity.getStatus())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
